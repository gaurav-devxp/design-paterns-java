package dev.gaurav.patterns.creational.abstractfactory;

/**
 * Abstract Product: a UI text input field.
 */
public interface TextField {

    /**
     * Returns a string representation of the rendered text field.
     *
     * @return rendered text field markup
     */
    String render();

    /**
     * Returns the placeholder text shown when the field is empty.
     *
     * @return placeholder text
     */
    String placeholder();

    /**
     * Returns the current value entered in the field.
     *
     * @return current field value
     */
    String getValue();
}
