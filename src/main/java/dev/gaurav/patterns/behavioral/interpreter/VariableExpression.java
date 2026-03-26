package dev.gaurav.patterns.behavioral.interpreter;

import java.util.Objects;

/**
 * Terminal Expression — looks up a named boolean variable in the {@link Context}.
 */
public final class VariableExpression implements Expression {

    private final String name;

    /**
     * @param name the variable name to look up (must not be null)
     */
    public VariableExpression(String name) {
        this.name = Objects.requireNonNull(name, "variable name must not be null");
    }

    @Override
    public boolean interpret(Context context) {
        return context.lookup(name);
    }

    public String getName() { return name; }

    @Override
    public String toString() { return name; }
}
