package dev.gaurav.patterns.behavioral.visitor;

/**
 * Concrete Visitor — renders each document element as an HTML snippet.
 */
public final class HtmlExportVisitor implements DocumentVisitor {

    private final StringBuilder html = new StringBuilder();

    @Override
    public void visit(Paragraph paragraph) {
        html.append("<p>").append(escape(paragraph.getText())).append("</p>\n");
    }

    @Override
    public void visit(Heading heading) {
        String tag = "h" + heading.getLevel();
        html.append("<").append(tag).append(">")
            .append(escape(heading.getText()))
            .append("</").append(tag).append(">\n");
    }

    @Override
    public void visit(ImageElement image) {
        html.append("<img src=\"").append(escape(image.getSrc()))
            .append("\" alt=\"").append(escape(image.getAltText()))
            .append("\" />\n");
    }

    @Override
    public void visit(HyperlinkText hyperlink) {
        html.append("<a href=\"").append(escape(hyperlink.getUrl())).append("\">")
            .append(escape(hyperlink.getDisplayText()))
            .append("</a>\n");
    }

    /** @return the accumulated HTML output so far */
    public String getHtml() {
        return html.toString();
    }

    private String escape(String text) {
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;");
    }
}
