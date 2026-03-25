package dev.gaurav.patterns.creational.abstractfactory;

import java.util.Objects;

/**
 * Concrete Product: a Dark-theme checkbox.
 */
public record DarkCheckbox(String label, boolean checked) implements Checkbox {

    public DarkCheckbox {
        Objects.requireNonNull(label, "label must not be null");
    }

    @Override
    public boolean isChecked() {
        return checked;
    }

    @Override
    public String render() {
        String state = checked ? "checked" : "";
        return "<input type='checkbox' class='checkbox-dark' %s /> %s".formatted(state, label);
    }
}
