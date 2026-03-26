package dev.gaurav.patterns.behavioral.memento;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit and integration tests for the Memento pattern: {@link CodeEditor} and {@link SnapshotHistory}.
 */
@DisplayName("Memento: CodeEditor snapshot history")
class MementoEditorTest {

    private CodeEditor editor;
    private SnapshotHistory history;

    @BeforeEach
    void setUp() {
        editor = new CodeEditor();
        history = new SnapshotHistory();
    }

    // -------------------------------------------------------------------------
    // CodeEditor — originator behaviour
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("CodeEditor (originator)")
    class EditorTests {

        @Test
        @DisplayName("New editor starts with empty content")
        void newEditor_startsEmpty() {
            assertAll(
                    () -> assertEquals("", editor.getContent()),
                    () -> assertEquals(0, editor.getCursorPosition())
            );
        }

        @Test
        @DisplayName("setContent() updates content and moves cursor to end")
        void setContent_updatesCursorToEnd() {
            editor.setContent("Hello");
            assertAll(
                    () -> assertEquals("Hello", editor.getContent()),
                    () -> assertEquals(5, editor.getCursorPosition())
            );
        }

        @Test
        @DisplayName("type() inserts text at cursor position")
        void type_insertsAtCursor() {
            editor.setContent("Hello World");
            editor.setCursorPosition(5);
            editor.type(",");
            assertEquals("Hello, World", editor.getContent());
        }

        @Test
        @DisplayName("save() creates a snapshot with current content and cursor")
        void save_capturesCurrentState() {
            editor.setContent("Draft content");
            editor.setCursorPosition(5);
            EditorSnapshot snap = editor.save();

            assertAll(
                    () -> assertEquals("Draft content", snap.getContent()),
                    () -> assertEquals(5, snap.getCursorPosition()),
                    () -> assertNotNull(snap.getSavedAt())
            );
        }

        @Test
        @DisplayName("restore() sets content and cursor from snapshot")
        void restore_restoresState() {
            editor.setContent("Version 1");
            EditorSnapshot snap = editor.save();

            editor.setContent("Version 2 — lots of changes");
            editor.restore(snap);

            assertAll(
                    () -> assertEquals("Version 1", editor.getContent()),
                    () -> assertEquals(9, editor.getCursorPosition())
            );
        }

        @Test
        @DisplayName("Snapshot is independent — mutating editor after save() doesn't change snapshot")
        void snapshot_isIndependentOfEditorState() {
            editor.setContent("Original");
            EditorSnapshot snap = editor.save();

            editor.setContent("Modified");

            assertEquals("Original", snap.getContent(),
                    "Snapshot must not be affected by subsequent editor changes");
        }
    }

    // -------------------------------------------------------------------------
    // SnapshotHistory — caretaker behaviour
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("SnapshotHistory (caretaker)")
    class HistoryTests {

        @Test
        @DisplayName("isEmpty() is true for a fresh history")
        void history_isEmptyInitially() {
            assertTrue(history.isEmpty());
        }

        @Test
        @DisplayName("push() and size() track stored snapshots")
        void push_incrementsSize() {
            history.push(editor.save());
            history.push(editor.save());
            assertEquals(2, history.size());
        }

        @Test
        @DisplayName("pop() returns the most recently pushed snapshot (LIFO)")
        void pop_returnsMostRecentSnapshot() {
            editor.setContent("State 1");
            EditorSnapshot snap1 = editor.save();
            history.push(snap1);

            editor.setContent("State 2");
            EditorSnapshot snap2 = editor.save();
            history.push(snap2);

            Optional<EditorSnapshot> popped = history.pop();
            assertTrue(popped.isPresent());
            assertSame(snap2, popped.get(), "pop() must return the most recent snapshot");
        }

        @Test
        @DisplayName("pop() returns Optional.empty() when history is empty")
        void pop_returnsEmptyWhenHistoryEmpty() {
            assertTrue(history.pop().isEmpty());
        }

        @Test
        @DisplayName("Bounded history discards oldest when limit is reached")
        void boundedHistory_discardsOldestOnOverflow() {
            SnapshotHistory bounded = new SnapshotHistory(2);

            editor.setContent("State 1"); EditorSnapshot s1 = editor.save(); bounded.push(s1);
            editor.setContent("State 2"); EditorSnapshot s2 = editor.save(); bounded.push(s2);
            editor.setContent("State 3"); EditorSnapshot s3 = editor.save(); bounded.push(s3);

            assertEquals(2, bounded.size(), "Bounded history must not exceed its limit");

            // Most recent two should be retained
            Optional<EditorSnapshot> latest = bounded.pop();
            assertTrue(latest.isPresent());
            assertEquals("State 3", latest.get().getContent());
        }
    }

    // -------------------------------------------------------------------------
    // Integration — realistic undo session
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Integration — undo session")
    class IntegrationTests {

        @Test
        @DisplayName("Three-step typing session can be fully undone")
        void undoSession_restoresAllVersions() {
            // Step 1
            editor.setContent("public class");
            history.push(editor.save());

            // Step 2
            editor.type(" Foo");
            history.push(editor.save());

            // Step 3
            editor.type(" {");

            assertEquals("public class Foo {", editor.getContent());

            // Undo step 3
            editor.restore(history.pop().orElseThrow());
            assertEquals("public class Foo", editor.getContent());

            // Undo step 2
            editor.restore(history.pop().orElseThrow());
            assertEquals("public class", editor.getContent());

            // No more history
            assertTrue(history.isEmpty());
        }

        @Test
        @DisplayName("Restoring does not corrupt history — further undos still work")
        void restore_doesNotCorruptHistory() {
            editor.setContent("Line 1");
            history.push(editor.save());
            editor.setContent("Line 2");
            history.push(editor.save());
            editor.setContent("Line 3");

            history.pop().ifPresent(editor::restore);  // back to "Line 2"
            assertEquals("Line 2", editor.getContent());

            history.pop().ifPresent(editor::restore);  // back to "Line 1"
            assertEquals("Line 1", editor.getContent());
        }
    }
}
