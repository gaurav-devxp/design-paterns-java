package dev.gaurav.patterns.behavioral.visitor;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit and integration tests for the Visitor pattern: document element visitors.
 */
@DisplayName("Visitor: Document element processing")
class DocumentVisitorTest {

    // -------------------------------------------------------------------------
    // WordCountVisitor
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("WordCountVisitor")
    class WordCountTests {

        @Test
        @DisplayName("Counts words in a Paragraph")
        void wordCount_paragraph_countsCorrectly() {
            WordCountVisitor visitor = new WordCountVisitor();
            new Paragraph("The quick brown fox").accept(visitor);
            assertEquals(4, visitor.getWordCount());
        }

        @Test
        @DisplayName("Counts words in a Heading")
        void wordCount_heading_countsCorrectly() {
            WordCountVisitor visitor = new WordCountVisitor();
            new Heading("Introduction to Design Patterns", 1).accept(visitor);
            assertEquals(4, visitor.getWordCount());
        }

        @Test
        @DisplayName("Counts alt text words in an ImageElement")
        void wordCount_image_countsAltText() {
            WordCountVisitor visitor = new WordCountVisitor();
            new ImageElement("diagram.png", "UML class diagram").accept(visitor);
            assertEquals(3, visitor.getWordCount());
        }

        @Test
        @DisplayName("Counts display text words in a HyperlinkText")
        void wordCount_hyperlink_countsDisplayText() {
            WordCountVisitor visitor = new WordCountVisitor();
            new HyperlinkText("Click here to learn more", "https://example.com").accept(visitor);
            assertEquals(5, visitor.getWordCount());
        }

        @Test
        @DisplayName("Accumulates word count across all element types")
        void wordCount_multipleElements_accumulates() {
            List<DocumentElement> elements = List.of(
                    new Heading("Design Patterns", 1),               // 2 words
                    new Paragraph("The Gang of Four book"),           // 5 words
                    new ImageElement("cover.jpg", "Book cover"),      // 2 words
                    new HyperlinkText("Read online", "https://x.com") // 2 words
            );

            WordCountVisitor visitor = new WordCountVisitor();
            elements.forEach(e -> e.accept(visitor));

            assertEquals(11, visitor.getWordCount());
        }

        @Test
        @DisplayName("Empty paragraph contributes zero words")
        void wordCount_emptyParagraph_zeroWords() {
            WordCountVisitor visitor = new WordCountVisitor();
            new Paragraph("").accept(visitor);
            assertEquals(0, visitor.getWordCount());
        }

        @Test
        @DisplayName("Whitespace-only paragraph contributes zero words")
        void wordCount_whitespaceParagraph_zeroWords() {
            WordCountVisitor visitor = new WordCountVisitor();
            new Paragraph("   ").accept(visitor);
            assertEquals(0, visitor.getWordCount());
        }
    }

    // -------------------------------------------------------------------------
    // HtmlExportVisitor
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("HtmlExportVisitor")
    class HtmlExportTests {

        @Test
        @DisplayName("Paragraph renders as <p>text</p>")
        void html_paragraph_rendersAsP() {
            HtmlExportVisitor visitor = new HtmlExportVisitor();
            new Paragraph("Hello World").accept(visitor);
            assertTrue(visitor.getHtml().contains("<p>Hello World</p>"));
        }

        @Test
        @DisplayName("H1 Heading renders as <h1>text</h1>")
        void html_h1Heading_rendersAsH1() {
            HtmlExportVisitor visitor = new HtmlExportVisitor();
            new Heading("Introduction", 1).accept(visitor);
            assertTrue(visitor.getHtml().contains("<h1>Introduction</h1>"));
        }

        @Test
        @DisplayName("H3 Heading renders as <h3>text</h3>")
        void html_h3Heading_rendersAsH3() {
            HtmlExportVisitor visitor = new HtmlExportVisitor();
            new Heading("Sub-section", 3).accept(visitor);
            assertTrue(visitor.getHtml().contains("<h3>Sub-section</h3>"));
        }

        @Test
        @DisplayName("ImageElement renders as self-closing <img> with src and alt")
        void html_image_rendersSelfClosingImg() {
            HtmlExportVisitor visitor = new HtmlExportVisitor();
            new ImageElement("photo.jpg", "A scenic view").accept(visitor);
            String html = visitor.getHtml();
            assertAll(
                    () -> assertTrue(html.contains("src=\"photo.jpg\"")),
                    () -> assertTrue(html.contains("alt=\"A scenic view\"")),
                    () -> assertTrue(html.contains("<img "))
            );
        }

        @Test
        @DisplayName("HyperlinkText renders as <a href='url'>display</a>")
        void html_hyperlink_rendersAsAnchor() {
            HtmlExportVisitor visitor = new HtmlExportVisitor();
            new HyperlinkText("Click here", "https://example.com").accept(visitor);
            String html = visitor.getHtml();
            assertAll(
                    () -> assertTrue(html.contains("href=\"https://example.com\"")),
                    () -> assertTrue(html.contains(">Click here</a>"))
            );
        }

        @Test
        @DisplayName("Special characters in text are HTML-escaped")
        void html_specialChars_areEscaped() {
            HtmlExportVisitor visitor = new HtmlExportVisitor();
            new Paragraph("Use <b>bold</b> & \"quotes\"").accept(visitor);
            String html = visitor.getHtml();
            assertAll(
                    () -> assertFalse(html.contains("<b>"), "raw < must be escaped"),
                    () -> assertTrue(html.contains("&lt;b&gt;")),
                    () -> assertTrue(html.contains("&amp;")),
                    () -> assertTrue(html.contains("&quot;"))
            );
        }

        @Test
        @DisplayName("Multiple elements produce concatenated HTML")
        void html_multipleElements_areConcatenated() {
            HtmlExportVisitor visitor = new HtmlExportVisitor();
            new Heading("Title", 1).accept(visitor);
            new Paragraph("Body text.").accept(visitor);
            new HyperlinkText("More", "https://example.com").accept(visitor);

            String html = visitor.getHtml();
            assertAll(
                    () -> assertTrue(html.contains("<h1>")),
                    () -> assertTrue(html.contains("<p>")),
                    () -> assertTrue(html.contains("<a href="))
            );
        }
    }

    // -------------------------------------------------------------------------
    // Double-dispatch verification
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("accept() dispatches to the correct visit() overload for each element type")
    void doubleDispatch_callsCorrectOverload() {
        // Use a tracking visitor to verify dispatch
        List<DocumentElement> elements = List.of(
                new Paragraph("para"),
                new Heading("head", 2),
                new ImageElement("img.png", "alt"),
                new HyperlinkText("link", "url")
        );

        WordCountVisitor wc = new WordCountVisitor();
        elements.forEach(e -> e.accept(wc));

        // para=1, head=1, alt=1, link=1 → 4
        assertEquals(4, wc.getWordCount(),
                "Each element type must dispatch to its own visit() overload");
    }

    // -------------------------------------------------------------------------
    // Element validation
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Element construction validation")
    class ElementValidation {

        @Test
        @DisplayName("Paragraph throws NullPointerException for null text")
        void paragraph_throwsForNullText() {
            assertThrows(NullPointerException.class, () -> new Paragraph(null));
        }

        @Test
        @DisplayName("Heading throws IllegalArgumentException for level 0")
        void heading_throwsForLevelZero() {
            assertThrows(IllegalArgumentException.class, () -> new Heading("Title", 0));
        }

        @Test
        @DisplayName("Heading throws IllegalArgumentException for level 7")
        void heading_throwsForLevelSeven() {
            assertThrows(IllegalArgumentException.class, () -> new Heading("Title", 7));
        }
    }
}
