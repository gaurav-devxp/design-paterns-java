package dev.gaurav.patterns.creational.abstractfactory;

/**
 * Abstract Product: a UI checkbox component.
 */
public interface Checkbox {

    /**
     * Returns a string representation of the rendered checkbox.
     *
     * @return rendered checkbox markup
     */
    String render();

    /**
     * Returns whether the checkbox is currently checked.
     *
     * @return {@code true} if checked
     */
    boolean isChecked();

    /**
     * Returns the checkbox's display label.
     *
     * @return label text
     */
    String label();
}
