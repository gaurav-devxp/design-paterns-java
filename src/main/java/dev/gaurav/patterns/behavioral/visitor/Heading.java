package dev.gaurav.patterns.behavioral.visitor;

import java.util.Objects;

/** Concrete Element — a section heading with a configurable level (H1–H6). */
public final class Heading implements DocumentElement {

    private final String text;
    private final int level;   // 1–6

    /**
     * @param text  the heading text
     * @param level the heading level (1 = H1, 6 = H6)
     */
    public Heading(String text, int level) {
        this.text = Objects.requireNonNull(text, "text must not be null");
        if (level < 1 || level > 6) throw new IllegalArgumentException("level must be 1–6");
        this.level = level;
    }

    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visit(this);
    }

    public String getText() { return text; }
    public int getLevel()   { return level; }
}
