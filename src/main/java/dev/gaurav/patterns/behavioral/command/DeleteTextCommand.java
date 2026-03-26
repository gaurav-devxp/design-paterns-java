package dev.gaurav.patterns.behavioral.command;

import java.util.Objects;

/**
 * Concrete Command — deletes a range of text; undo re-inserts the deleted text.
 *
 * <p>The deleted text is captured at {@link #execute()} time so that {@link #undo()} can
 * restore it exactly, even if the document has changed since.
 */
public final class DeleteTextCommand implements Command {

    private final TextDocument document;
    private final int start;
    private final int end;
    private String deletedText;   // captured during execute()

    /**
     * @param document the document to modify (must not be null)
     * @param start    inclusive start index of the deletion range
     * @param end      exclusive end index of the deletion range
     */
    public DeleteTextCommand(TextDocument document, int start, int end) {
        this.document = Objects.requireNonNull(document, "document must not be null");
        this.start = start;
        this.end = end;
    }

    @Override
    public void execute() {
        deletedText = document.textAt(start, end);   // save before deleting
        document.delete(start, end);
    }

    @Override
    public void undo() {
        if (deletedText == null) {
            throw new IllegalStateException("execute() must be called before undo()");
        }
        document.insert(start, deletedText);
    }

    @Override
    public String describe() {
        return "Delete [%d, %d)".formatted(start, end);
    }
}
