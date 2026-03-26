package dev.gaurav.patterns.behavioral.command;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/**
 * Invoker — the text editor that executes commands and manages undo/redo history.
 *
 * <p>The editor maintains two stacks:
 * <ul>
 *   <li><b>undo stack</b> — commands that have been executed and can be reversed</li>
 *   <li><b>redo stack</b> — commands that have been undone and can be re-applied</li>
 * </ul>
 *
 * <p>The redo stack is cleared whenever a new command is executed (consistent with the
 * behaviour of standard editors like VS Code, IntelliJ, and Word).
 */
public final class TextEditor {

    private final TextDocument document;
    private final Deque<Command> undoStack = new ArrayDeque<>();
    private final Deque<Command> redoStack = new ArrayDeque<>();

    /**
     * @param document the document this editor operates on (must not be null)
     */
    public TextEditor(TextDocument document) {
        this.document = Objects.requireNonNull(document, "document must not be null");
    }

    /**
     * Executes a command, adds it to the undo stack, and clears the redo stack.
     *
     * @param command the command to execute (must not be null)
     */
    public void execute(Command command) {
        Objects.requireNonNull(command, "command must not be null");
        command.execute();
        undoStack.push(command);
        redoStack.clear();
    }

    /**
     * Undoes the most recently executed command and pushes it onto the redo stack.
     *
     * @return {@code true} if a command was undone, {@code false} if the undo stack was empty
     */
    public boolean undo() {
        if (undoStack.isEmpty()) {
            return false;
        }
        Command command = undoStack.pop();
        command.undo();
        redoStack.push(command);
        return true;
    }

    /**
     * Re-applies the most recently undone command and pushes it back onto the undo stack.
     *
     * @return {@code true} if a command was re-applied, {@code false} if the redo stack was empty
     */
    public boolean redo() {
        if (redoStack.isEmpty()) {
            return false;
        }
        Command command = redoStack.pop();
        command.execute();
        undoStack.push(command);
        return true;
    }

    /** @return {@code true} if there is at least one command that can be undone */
    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    /** @return {@code true} if there is at least one command that can be re-applied */
    public boolean canRedo() {
        return !redoStack.isEmpty();
    }

    /** @return the number of commands currently on the undo stack */
    public int undoStackSize() {
        return undoStack.size();
    }

    /** @return the current document content */
    public String getText() {
        return document.getText();
    }

    /** Returns the underlying document (for direct inspection in tests). */
    public TextDocument getDocument() {
        return document;
    }
}
