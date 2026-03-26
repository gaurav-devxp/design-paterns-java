package dev.gaurav.patterns.behavioral.command;

/**
 * Command interface in the Command pattern.
 *
 * <p><b>Pattern:</b> Command
 *
 * <p><b>Intent:</b> Encapsulate a request as an object, thereby letting you parameterise clients
 * with different requests, queue or log requests, and support undoable operations.
 *
 * <p><b>Problem it solves:</b> A text editor needs to support unlimited undo/redo. Without the
 * Command pattern, each edit operation is a direct method call — there is no way to replay it
 * in reverse. By wrapping each edit in a {@code Command} object that knows both how to
 * {@link #execute()} itself <em>and</em> how to {@link #undo()} itself, the {@link TextEditor}
 * (invoker) can maintain two stacks (undo / redo) and replay history in any direction without
 * knowing anything about the editing logic.
 *
 * <p><b>Participants:</b>
 * <ul>
 *   <li><b>Command</b> (this interface) — declares the interface for all operations</li>
 *   <li><b>ConcreteCommand</b> ({@link InsertTextCommand}, {@link DeleteTextCommand}) — implements
 *       execute/undo by calling operations on a Receiver</li>
 *   <li><b>Receiver</b> ({@link TextDocument}) — knows how to perform the work</li>
 *   <li><b>Invoker</b> ({@link TextEditor}) — asks the command to execute the request</li>
 * </ul>
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>Parameterise objects with operations (callback equivalent)</li>
 *   <li>Specify, queue, and execute requests at different times</li>
 *   <li>Support undo/redo</li>
 *   <li>Support transaction-style rollback</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Proliferation of command classes — one class per operation</li>
 *   <li>Commands can create temporal coupling if they hold state that becomes stale</li>
 * </ul>
 */
public interface Command {

    /**
     * Performs the operation encapsulated by this command.
     * After a successful call the command's state is sufficient to {@link #undo()} it.
     */
    void execute();

    /**
     * Reverses the effect of the most recent {@link #execute()} call.
     * Must not be called before {@link #execute()}.
     */
    void undo();

    /**
     * A short, human-readable description of this command (e.g., "Insert 'Hello' at 0").
     *
     * @return description string
     */
    String describe();
}
