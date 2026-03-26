package dev.gaurav.patterns.behavioral.interpreter;

import java.util.Objects;

/**
 * Non-terminal Expression — logical negation of a sub-expression.
 */
public final class NotExpression implements Expression {

    private final Expression operand;

    public NotExpression(Expression operand) {
        this.operand = Objects.requireNonNull(operand, "operand must not be null");
    }

    @Override
    public boolean interpret(Context context) {
        return !operand.interpret(context);
    }

    @Override
    public String toString() { return "(NOT %s)".formatted(operand); }
}
