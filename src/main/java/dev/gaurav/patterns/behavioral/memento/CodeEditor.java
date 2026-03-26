package dev.gaurav.patterns.behavioral.memento;

/**
 * Originator — a code editor whose state can be saved and restored via {@link EditorSnapshot}.
 *
 * <p>The editor knows how to produce a memento ({@link #save()}) and how to restore itself
 * from one ({@link #restore(EditorSnapshot)}). It does not know how many snapshots exist or
 * where they are stored — that is the caretaker's ({@link SnapshotHistory}) responsibility.
 */
public final class CodeEditor {

    private String content;
    private int cursorPosition;

    public CodeEditor() {
        this.content = "";
        this.cursorPosition = 0;
    }

    /**
     * Replaces the editor content with the given text and moves the cursor to the end.
     *
     * @param content the new content (must not be null)
     */
    public void setContent(String content) {
        if (content == null) throw new IllegalArgumentException("content must not be null");
        this.content = content;
        this.cursorPosition = content.length();
    }

    /**
     * Moves the cursor to the specified position.
     *
     * @param position 0-based character index (clamped to valid range)
     */
    public void setCursorPosition(int position) {
        this.cursorPosition = Math.clamp(position, 0, content.length());
    }

    /**
     * Appends text at the cursor position and advances the cursor.
     *
     * @param text the text to type
     */
    public void type(String text) {
        if (text == null) return;
        content = content.substring(0, cursorPosition) + text + content.substring(cursorPosition);
        cursorPosition += text.length();
    }

    /**
     * Creates and returns a memento containing the current editor state.
     *
     * @return a new {@link EditorSnapshot} — the originator's internal snapshot
     */
    public EditorSnapshot save() {
        return new EditorSnapshot(content, cursorPosition);
    }

    /**
     * Restores the editor to the state captured in the given snapshot.
     *
     * @param snapshot the snapshot to restore from (must not be null)
     */
    public void restore(EditorSnapshot snapshot) {
        if (snapshot == null) throw new IllegalArgumentException("snapshot must not be null");
        this.content = snapshot.getContent();
        this.cursorPosition = snapshot.getCursorPosition();
    }

    public String getContent() { return content; }
    public int getCursorPosition() { return cursorPosition; }
}
