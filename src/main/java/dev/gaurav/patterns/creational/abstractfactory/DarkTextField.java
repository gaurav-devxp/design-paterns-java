package dev.gaurav.patterns.creational.abstractfactory;

import java.util.Objects;

/**
 * Concrete Product: a Dark-theme text input field.
 */
public record DarkTextField(String placeholder) implements TextField {

    public DarkTextField {
        Objects.requireNonNull(placeholder, "placeholder must not be null");
    }

    @Override
    public String render() {
        return "<input class='input-dark' placeholder='%s' />".formatted(placeholder);
    }

    @Override
    public String getValue() {
        return "";
    }
}
