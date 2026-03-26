package dev.gaurav.patterns.behavioral.visitor;

import java.util.Objects;

/** Concrete Element — a hyperlink with display text and a URL. */
public final class HyperlinkText implements DocumentElement {

    private final String displayText;
    private final String url;

    public HyperlinkText(String displayText, String url) {
        this.displayText = Objects.requireNonNull(displayText, "displayText must not be null");
        this.url = Objects.requireNonNull(url, "url must not be null");
    }

    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visit(this);
    }

    public String getDisplayText() { return displayText; }
    public String getUrl()         { return url; }
}
