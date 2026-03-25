package dev.gaurav.patterns.creational.abstractfactory;

import java.util.Objects;

/**
 * Concrete Product: a Light-theme button.
 */
public record LightButton(String label) implements Button {

    public LightButton {
        Objects.requireNonNull(label, "label must not be null");
    }

    @Override
    public String render() {
        return "<button class='btn-light'>%s</button>".formatted(label);
    }

    @Override
    public String onClick() {
        return "[Light] Button '%s' activated".formatted(label);
    }
}
