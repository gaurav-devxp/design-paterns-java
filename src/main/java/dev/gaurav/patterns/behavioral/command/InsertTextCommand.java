package dev.gaurav.patterns.behavioral.command;

import java.util.Objects;

/**
 * Concrete Command — inserts a string at a given position; undo deletes it.
 */
public final class InsertTextCommand implements Command {

    private final TextDocument document;
    private final int position;
    private final String text;

    /**
     * @param document the document to modify (must not be null)
     * @param position the insertion point (0-based character index)
     * @param text     the text to insert (must not be null)
     */
    public InsertTextCommand(TextDocument document, int position, String text) {
        this.document = Objects.requireNonNull(document, "document must not be null");
        this.text = Objects.requireNonNull(text, "text must not be null");
        this.position = position;
    }

    @Override
    public void execute() {
        document.insert(position, text);
    }

    @Override
    public void undo() {
        document.delete(position, position + text.length());
    }

    @Override
    public String describe() {
        return "Insert '%s' at %d".formatted(text, position);
    }
}
