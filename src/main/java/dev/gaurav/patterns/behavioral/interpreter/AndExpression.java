package dev.gaurav.patterns.behavioral.interpreter;

import java.util.Objects;

/**
 * Non-terminal Expression — logical AND of two sub-expressions.
 *
 * <p>Evaluates to {@code true} only if both operands evaluate to {@code true}.
 */
public final class AndExpression implements Expression {

    private final Expression left;
    private final Expression right;

    public AndExpression(Expression left, Expression right) {
        this.left  = Objects.requireNonNull(left, "left must not be null");
        this.right = Objects.requireNonNull(right, "right must not be null");
    }

    @Override
    public boolean interpret(Context context) {
        return left.interpret(context) && right.interpret(context);
    }

    @Override
    public String toString() { return "(%s AND %s)".formatted(left, right); }
}
