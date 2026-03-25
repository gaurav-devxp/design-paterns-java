package dev.gaurav.patterns.creational.abstractfactory;

import java.util.Objects;

/**
 * Concrete Product: a Dark-theme button.
 */
public record DarkButton(String label) implements Button {

    public DarkButton {
        Objects.requireNonNull(label, "label must not be null");
    }

    @Override
    public String render() {
        return "<button class='btn-dark'>%s</button>".formatted(label);
    }

    @Override
    public String onClick() {
        return "[Dark] Button '%s' activated".formatted(label);
    }
}
