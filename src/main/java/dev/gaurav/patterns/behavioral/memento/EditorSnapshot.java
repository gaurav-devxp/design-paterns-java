package dev.gaurav.patterns.behavioral.memento;

import java.time.Instant;
import java.util.Objects;

/**
 * Memento — an opaque snapshot of a {@link CodeEditor}'s state at a point in time.
 *
 * <p><b>Pattern:</b> Memento
 *
 * <p><b>Intent:</b> Without violating encapsulation, capture and externalise an object's
 * internal state so that the object can be restored to this state later.
 *
 * <p><b>Key design decision:</b> The memento's fields are {@code private final} and its
 * constructor is package-private, so only {@link CodeEditor} (in the same package) can
 * create instances. {@link SnapshotHistory} (the caretaker) can store and return snapshots
 * but cannot inspect their contents — preserving the originator's encapsulation.
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>A snapshot of an object's state must be saved so it can be restored later</li>
 *   <li>A direct interface to obtain the state would expose implementation details
 *       and break the object's encapsulation</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Can be expensive if the originator's state is large — consider lazy/incremental snapshots</li>
 *   <li>The caretaker must manage snapshot lifecycle to avoid memory leaks</li>
 * </ul>
 */
public final class EditorSnapshot {

    private final String content;
    private final int cursorPosition;
    private final Instant savedAt;

    /** Package-private — only {@link CodeEditor} may create snapshots. */
    EditorSnapshot(String content, int cursorPosition) {
        this.content = Objects.requireNonNull(content);
        this.cursorPosition = cursorPosition;
        this.savedAt = Instant.now();
    }

    /** Package-private accessors — only {@link CodeEditor} may read snapshot state. */
    String getContent() { return content; }
    int getCursorPosition() { return cursorPosition; }

    /** The timestamp at which this snapshot was created (readable by caretakers for display). */
    public Instant getSavedAt() { return savedAt; }

    @Override
    public String toString() {
        return "Snapshot{cursor=%d, savedAt=%s, content='%s'}".formatted(
                cursorPosition, savedAt, content.length() > 20 ? content.substring(0, 20) + "…" : content);
    }
}
