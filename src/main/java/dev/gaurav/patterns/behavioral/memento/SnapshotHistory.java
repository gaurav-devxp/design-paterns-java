package dev.gaurav.patterns.behavioral.memento;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;

/**
 * Caretaker — manages the stack of {@link EditorSnapshot} objects.
 *
 * <p>The caretaker never inspects or modifies the contents of a memento — it only stores and
 * returns them. All meaningful state lives inside the snapshot; the caretaker is deliberately
 * kept ignorant of it.
 */
public final class SnapshotHistory {

    private final Deque<EditorSnapshot> history = new ArrayDeque<>();
    private final int maxSnapshots;

    /**
     * Creates a history with an unlimited number of snapshots.
     */
    public SnapshotHistory() {
        this(Integer.MAX_VALUE);
    }

    /**
     * Creates a history with a bounded number of snapshots. When the limit is reached
     * the oldest snapshot is discarded.
     *
     * @param maxSnapshots the maximum number of snapshots to retain (must be ≥ 1)
     */
    public SnapshotHistory(int maxSnapshots) {
        if (maxSnapshots < 1) throw new IllegalArgumentException("maxSnapshots must be >= 1");
        this.maxSnapshots = maxSnapshots;
    }

    /**
     * Pushes a snapshot onto the history stack. If the history is full, the oldest
     * snapshot is silently dropped.
     *
     * @param snapshot the snapshot to save
     */
    public void push(EditorSnapshot snapshot) {
        if (snapshot == null) throw new IllegalArgumentException("snapshot must not be null");
        if (history.size() >= maxSnapshots) {
            // remove the oldest (bottom of the deque)
            ((ArrayDeque<EditorSnapshot>) history).removeLast();
        }
        history.push(snapshot);
    }

    /**
     * Removes and returns the most recent snapshot, if any.
     *
     * @return the latest snapshot, or {@link Optional#empty()} if history is empty
     */
    public Optional<EditorSnapshot> pop() {
        return history.isEmpty() ? Optional.empty() : Optional.of(history.pop());
    }

    /** @return {@code true} if there are no saved snapshots */
    public boolean isEmpty() {
        return history.isEmpty();
    }

    /** @return the number of snapshots currently stored */
    public int size() {
        return history.size();
    }
}
