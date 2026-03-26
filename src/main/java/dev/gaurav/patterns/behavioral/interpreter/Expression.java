package dev.gaurav.patterns.behavioral.interpreter;

/**
 * Abstract Expression interface in the Interpreter pattern.
 *
 * <p><b>Pattern:</b> Interpreter
 *
 * <p><b>Intent:</b> Given a language, define a representation for its grammar along with an
 * interpreter that uses the representation to interpret sentences in the language.
 *
 * <p><b>Problem it solves:</b> A rule engine needs to evaluate boolean expressions like
 * {@code (isAdmin AND isActive) OR isOwner}. Without Interpreter, evaluating such expressions
 * requires a tightly coupled parser/evaluator. Interpreter encodes each grammar rule as a class
 * and composes expressions into an Abstract Syntax Tree (AST) whose nodes evaluate themselves.
 * New operators (e.g., XOR) are added as new classes — no existing expression classes change.
 *
 * <p><b>Grammar for this implementation:</b>
 * <pre>
 *   Expression   := Terminal | NonTerminal
 *   Terminal     := VariableExpression | LiteralExpression
 *   NonTerminal  := AndExpression | OrExpression | NotExpression
 * </pre>
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>The grammar is simple and the language sentences are short</li>
 *   <li>Efficiency is not a primary concern (the pattern is not efficient for complex grammars)</li>
 *   <li>You need a grammar to be extensible with new rules</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>A class per grammar rule can lead to many classes for complex grammars</li>
 *   <li>Not appropriate for performance-critical parsing</li>
 * </ul>
 *
 * <p>Terminal expressions: {@link VariableExpression}, {@link LiteralExpression}.
 * Non-terminal expressions: {@link AndExpression}, {@link OrExpression}, {@link NotExpression}.
 */
public sealed interface Expression
        permits VariableExpression, LiteralExpression, AndExpression, OrExpression, NotExpression {

    /**
     * Evaluates this expression against the given context.
     *
     * @param context the variable bindings to use during evaluation
     * @return the boolean result of this expression
     */
    boolean interpret(Context context);
}
