package dev.gaurav.patterns.behavioral.visitor;

/**
 * Element interface — implemented by every node in the document structure.
 *
 * <p>The single {@link #accept(DocumentVisitor)} method is the entry point for double dispatch.
 * Each concrete element calls {@code visitor.visit(this)}, binding the correct overload.
 */
public interface DocumentElement {

    /**
     * Accepts a visitor, triggering double dispatch to the correct {@code visit} overload.
     *
     * @param visitor the visitor to accept
     */
    void accept(DocumentVisitor visitor);
}
