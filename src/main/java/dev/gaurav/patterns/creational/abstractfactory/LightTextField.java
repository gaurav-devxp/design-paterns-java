package dev.gaurav.patterns.creational.abstractfactory;

import java.util.Objects;

/**
 * Concrete Product: a Light-theme text input field.
 */
public record LightTextField(String placeholder) implements TextField {

    public LightTextField {
        Objects.requireNonNull(placeholder, "placeholder must not be null");
    }

    @Override
    public String render() {
        return "<input class='input-light' placeholder='%s' />".formatted(placeholder);
    }

    @Override
    public String getValue() {
        return "";
    }
}
