package dev.gaurav.patterns.behavioral.interpreter;

/**
 * Terminal Expression — a boolean constant ({@code true} or {@code false}).
 */
public final class LiteralExpression implements Expression {

    private final boolean value;

    public LiteralExpression(boolean value) {
        this.value = value;
    }

    @Override
    public boolean interpret(Context context) {
        return value;
    }

    @Override
    public String toString() { return Boolean.toString(value); }
}
