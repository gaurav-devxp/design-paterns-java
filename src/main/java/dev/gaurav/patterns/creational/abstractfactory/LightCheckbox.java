package dev.gaurav.patterns.creational.abstractfactory;

import java.util.Objects;

/**
 * Concrete Product: a Light-theme checkbox.
 */
public record LightCheckbox(String label, boolean checked) implements Checkbox {

    public LightCheckbox {
        Objects.requireNonNull(label, "label must not be null");
    }

    @Override
    public boolean isChecked() {
        return checked;
    }

    @Override
    public String render() {
        String state = checked ? "checked" : "";
        return "<input type='checkbox' class='checkbox-light' %s /> %s".formatted(state, label);
    }
}
