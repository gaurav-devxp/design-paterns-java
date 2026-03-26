package dev.gaurav.patterns.behavioral.command;

/**
 * Receiver — the text document that concrete commands operate on.
 *
 * <p>Exposes low-level insert/delete primitives that commands call.
 * The document itself has no knowledge of the Command pattern.
 */
public final class TextDocument {

    private final StringBuilder content = new StringBuilder();

    /**
     * Inserts {@code text} at the given {@code position}.
     *
     * @param position the character index to insert at (0 = prepend, {@code length()} = append)
     * @param text     the text to insert (must not be null)
     * @throws IndexOutOfBoundsException if position is out of range
     */
    public void insert(int position, String text) {
        if (text == null) throw new IllegalArgumentException("text must not be null");
        content.insert(position, text);
    }

    /**
     * Deletes characters in the range [{@code start}, {@code end}).
     *
     * @param start inclusive start index
     * @param end   exclusive end index
     * @throws IndexOutOfBoundsException if the range is invalid
     */
    public void delete(int start, int end) {
        content.delete(start, end);
    }

    /**
     * Returns the text currently occupying the range [{@code start}, {@code end}).
     *
     * @param start inclusive start index
     * @param end   exclusive end index
     * @return substring
     */
    public String textAt(int start, int end) {
        return content.substring(start, end);
    }

    /** @return the full document text */
    public String getText() {
        return content.toString();
    }

    /** @return the current length of the document in characters */
    public int length() {
        return content.length();
    }
}
