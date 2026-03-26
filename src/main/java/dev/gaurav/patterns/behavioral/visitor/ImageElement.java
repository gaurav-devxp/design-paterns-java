package dev.gaurav.patterns.behavioral.visitor;

import java.util.Objects;

/** Concrete Element — an embedded image with alt text. */
public final class ImageElement implements DocumentElement {

    private final String src;
    private final String altText;

    public ImageElement(String src, String altText) {
        this.src = Objects.requireNonNull(src, "src must not be null");
        this.altText = Objects.requireNonNull(altText, "altText must not be null");
    }

    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visit(this);
    }

    public String getSrc()     { return src; }
    public String getAltText() { return altText; }
}
