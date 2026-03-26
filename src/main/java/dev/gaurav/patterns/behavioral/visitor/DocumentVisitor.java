package dev.gaurav.patterns.behavioral.visitor;

/**
 * Visitor interface in the Visitor pattern.
 *
 * <p><b>Pattern:</b> Visitor
 *
 * <p><b>Intent:</b> Represent an operation to be performed on the elements of an object structure.
 * Visitor lets you define a new operation without changing the classes of the elements on which
 * it operates.
 *
 * <p><b>Problem it solves:</b> A document is composed of paragraphs, headings, images, and
 * hyperlinks. Multiple operations need to work across all element types: word counting, HTML
 * export, plain-text rendering, accessibility auditing. Without Visitor, each new operation
 * requires adding a method to every element class, violating the Open/Closed Principle.
 * With Visitor, new operations are added as new Visitor classes; the element hierarchy never changes.
 *
 * <p><b>The Double-Dispatch mechanism:</b>
 * Java normally dispatches method calls based only on the receiver's type (single dispatch).
 * Visitor achieves double dispatch: the element calls {@code visitor.visit(this)}, and the
 * visitor is resolved to the correct overload based on the element's concrete type.
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>Many distinct and unrelated operations need to be performed on an object structure,
 *       and you don't want to pollute their classes</li>
 *   <li>The classes in the object structure rarely change, but you frequently add new operations</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Adding a new element type requires updating every visitor class</li>
 *   <li>Breaks encapsulation — visitors may need to access element internals</li>
 * </ul>
 *
 * <p>Concrete visitors: {@link WordCountVisitor}, {@link HtmlExportVisitor}.
 */
public interface DocumentVisitor {

    void visit(Paragraph paragraph);

    void visit(Heading heading);

    void visit(ImageElement image);

    void visit(HyperlinkText hyperlink);
}
