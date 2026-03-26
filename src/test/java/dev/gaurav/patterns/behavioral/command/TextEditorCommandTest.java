package dev.gaurav.patterns.behavioral.command;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit and integration tests for the Command pattern: {@link TextEditor} with undo/redo.
 */
@DisplayName("Command: TextEditor undo/redo")
class TextEditorCommandTest {

    private TextDocument document;
    private TextEditor editor;

    @BeforeEach
    void setUp() {
        document = new TextDocument();
        editor = new TextEditor(document);
    }

    // -------------------------------------------------------------------------
    // InsertTextCommand
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("InsertTextCommand")
    class InsertTests {

        @Test
        @DisplayName("execute() inserts text at the specified position")
        void insert_execute_insertsText() {
            editor.execute(new InsertTextCommand(document, 0, "Hello"));
            assertEquals("Hello", editor.getText());
        }

        @Test
        @DisplayName("execute() appends when position equals document length")
        void insert_execute_appendsAtEnd() {
            editor.execute(new InsertTextCommand(document, 0, "Hello"));
            editor.execute(new InsertTextCommand(document, 5, " World"));
            assertEquals("Hello World", editor.getText());
        }

        @Test
        @DisplayName("undo() removes the inserted text")
        void insert_undo_removesInsertedText() {
            editor.execute(new InsertTextCommand(document, 0, "Hello"));
            editor.undo();
            assertEquals("", editor.getText());
        }

        @Test
        @DisplayName("describe() returns a readable summary")
        void insert_describe_returnsSummary() {
            Command cmd = new InsertTextCommand(document, 3, "World");
            assertTrue(cmd.describe().contains("World"));
            assertTrue(cmd.describe().contains("3"));
        }
    }

    // -------------------------------------------------------------------------
    // DeleteTextCommand
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("DeleteTextCommand")
    class DeleteTests {

        @BeforeEach
        void insertContent() {
            editor.execute(new InsertTextCommand(document, 0, "Hello World"));
        }

        @Test
        @DisplayName("execute() deletes the specified character range")
        void delete_execute_deletesRange() {
            editor.execute(new DeleteTextCommand(document, 5, 11));
            assertEquals("Hello", editor.getText());
        }

        @Test
        @DisplayName("undo() restores the deleted text at the correct position")
        void delete_undo_restoresText() {
            editor.execute(new DeleteTextCommand(document, 6, 11));
            editor.undo();  // undo the delete
            assertEquals("Hello World", editor.getText());
        }

        @Test
        @DisplayName("undo() before execute() throws IllegalStateException")
        void delete_undoBeforeExecute_throws() {
            DeleteTextCommand cmd = new DeleteTextCommand(document, 0, 5);
            assertThrows(IllegalStateException.class, cmd::undo);
        }
    }

    // -------------------------------------------------------------------------
    // Undo stack behaviour
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Undo stack")
    class UndoStack {

        @Test
        @DisplayName("canUndo() is false on a fresh editor")
        void canUndo_falseOnFreshEditor() {
            assertFalse(editor.canUndo());
        }

        @Test
        @DisplayName("canUndo() is true after executing a command")
        void canUndo_trueAfterExecute() {
            editor.execute(new InsertTextCommand(document, 0, "Hi"));
            assertTrue(editor.canUndo());
        }

        @Test
        @DisplayName("undo() returns false when stack is empty")
        void undo_returnsFalseWhenEmpty() {
            assertFalse(editor.undo());
        }

        @Test
        @DisplayName("Multiple undos walk back through history in LIFO order")
        void multipleUndos_walkBackLIFO() {
            editor.execute(new InsertTextCommand(document, 0, "A"));
            editor.execute(new InsertTextCommand(document, 1, "B"));
            editor.execute(new InsertTextCommand(document, 2, "C"));

            editor.undo();  // undo C
            assertEquals("AB", editor.getText());
            editor.undo();  // undo B
            assertEquals("A", editor.getText());
            editor.undo();  // undo A
            assertEquals("", editor.getText());
        }
    }

    // -------------------------------------------------------------------------
    // Redo stack behaviour
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Redo stack")
    class RedoStack {

        @Test
        @DisplayName("canRedo() is false on a fresh editor")
        void canRedo_falseOnFreshEditor() {
            assertFalse(editor.canRedo());
        }

        @Test
        @DisplayName("canRedo() is true after an undo")
        void canRedo_trueAfterUndo() {
            editor.execute(new InsertTextCommand(document, 0, "Hi"));
            editor.undo();
            assertTrue(editor.canRedo());
        }

        @Test
        @DisplayName("redo() re-applies the last undone command")
        void redo_reAppliesLastUndone() {
            editor.execute(new InsertTextCommand(document, 0, "Hello"));
            editor.undo();
            editor.redo();
            assertEquals("Hello", editor.getText());
        }

        @Test
        @DisplayName("redo() returns false when redo stack is empty")
        void redo_returnsFalseWhenEmpty() {
            assertFalse(editor.redo());
        }

        @Test
        @DisplayName("Executing a new command clears the redo stack")
        void newExecute_clearsRedoStack() {
            editor.execute(new InsertTextCommand(document, 0, "Hello"));
            editor.undo();
            assertTrue(editor.canRedo());

            editor.execute(new InsertTextCommand(document, 0, "World"));  // new command

            assertFalse(editor.canRedo(), "Redo stack must be cleared after a new command");
        }
    }

    // -------------------------------------------------------------------------
    // Integration — realistic editing session
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Integration — realistic editing session")
    class Integration {

        @Test
        @DisplayName("Type 'Hello World', delete ' World', undo delete restores full text")
        void editingSession_undoRestoresState() {
            editor.execute(new InsertTextCommand(document, 0, "Hello World"));
            editor.execute(new DeleteTextCommand(document, 5, 11));

            assertEquals("Hello", editor.getText());

            editor.undo();  // undo delete

            assertEquals("Hello World", editor.getText());
        }

        @Test
        @DisplayName("Type, undo, redo produces the same final state as just typing")
        void undoThenRedo_reproducesOriginalState() {
            editor.execute(new InsertTextCommand(document, 0, "Hello"));
            editor.execute(new InsertTextCommand(document, 5, " World"));

            editor.undo();
            editor.undo();

            editor.redo();
            editor.redo();

            assertEquals("Hello World", editor.getText());
        }

        @Test
        @DisplayName("Mixed insert/delete operations maintain consistent document state")
        void mixedOperations_maintainConsistency() {
            editor.execute(new InsertTextCommand(document, 0, "The quick fox"));
            editor.execute(new DeleteTextCommand(document, 4, 9));   // delete "quick"
            editor.execute(new InsertTextCommand(document, 4, "lazy"));

            assertEquals("The lazy fox", editor.getText());

            editor.undo();  // undo "lazy" insert → "The  fox"
            editor.undo();  // undo "quick" delete → "The quick fox"

            assertEquals("The quick fox", editor.getText());
        }
    }
}
