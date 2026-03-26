package dev.gaurav.patterns.behavioral.interpreter;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Context — holds the variable bindings used when interpreting expressions.
 *
 * <p>Variables are looked up by name (case-insensitive) during expression evaluation.
 */
public final class Context {

    private final Map<String, Boolean> variables = new HashMap<>();

    /**
     * Sets a variable binding.
     *
     * @param name  the variable name (case-insensitive)
     * @param value the boolean value to assign
     */
    public void set(String name, boolean value) {
        Objects.requireNonNull(name, "variable name must not be null");
        variables.put(name.toLowerCase(), value);
    }

    /**
     * Looks up a variable by name.
     *
     * @param name the variable name (case-insensitive)
     * @return the boolean value assigned to this variable
     * @throws IllegalArgumentException if the variable has not been set
     */
    public boolean lookup(String name) {
        Objects.requireNonNull(name, "variable name must not be null");
        String key = name.toLowerCase();
        if (!variables.containsKey(key)) {
            throw new IllegalArgumentException("Undefined variable: " + name);
        }
        return variables.get(key);
    }

    /** @return {@code true} if a binding for this name exists */
    public boolean isDefined(String name) {
        return variables.containsKey(name.toLowerCase());
    }
}
