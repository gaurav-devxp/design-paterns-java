package dev.gaurav.patterns.behavioral.visitor;

import java.util.Objects;

/** Concrete Element — a paragraph of body text. */
public final class Paragraph implements DocumentElement {

    private final String text;

    public Paragraph(String text) {
        this.text = Objects.requireNonNull(text, "text must not be null");
    }

    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visit(this);
    }

    public String getText() { return text; }
}
