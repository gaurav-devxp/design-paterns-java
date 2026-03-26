package dev.gaurav.patterns.behavioral.visitor;

/**
 * Concrete Visitor — counts words across textual document elements.
 *
 * <p>Images contribute their alt text; hyperlinks contribute their display text.
 */
public final class WordCountVisitor implements DocumentVisitor {

    private int wordCount = 0;

    @Override
    public void visit(Paragraph paragraph) {
        wordCount += countWords(paragraph.getText());
    }

    @Override
    public void visit(Heading heading) {
        wordCount += countWords(heading.getText());
    }

    @Override
    public void visit(ImageElement image) {
        wordCount += countWords(image.getAltText());
    }

    @Override
    public void visit(HyperlinkText hyperlink) {
        wordCount += countWords(hyperlink.getDisplayText());
    }

    /** @return the total word count accumulated across all visited elements */
    public int getWordCount() {
        return wordCount;
    }

    private int countWords(String text) {
        String trimmed = text.trim();
        if (trimmed.isEmpty()) return 0;
        return trimmed.split("\\s+").length;
    }
}
