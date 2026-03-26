package dev.gaurav.patterns.behavioral.interpreter;

import java.util.Objects;

/**
 * Non-terminal Expression — logical OR of two sub-expressions.
 *
 * <p>Evaluates to {@code true} if at least one operand evaluates to {@code true}.
 */
public final class OrExpression implements Expression {

    private final Expression left;
    private final Expression right;

    public OrExpression(Expression left, Expression right) {
        this.left  = Objects.requireNonNull(left, "left must not be null");
        this.right = Objects.requireNonNull(right, "right must not be null");
    }

    @Override
    public boolean interpret(Context context) {
        return left.interpret(context) || right.interpret(context);
    }

    @Override
    public String toString() { return "(%s OR %s)".formatted(left, right); }
}
