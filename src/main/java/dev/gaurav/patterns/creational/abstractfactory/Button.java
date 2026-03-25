package dev.gaurav.patterns.creational.abstractfactory;

/**
 * Abstract Product: a UI button component.
 *
 * <p>All concrete button implementations across different UI themes must satisfy this contract.
 * The client ({@link UIApplication}) programs to this interface and is unaware of which
 * concrete implementation it receives.
 */
public interface Button {

    /**
     * Returns an HTML/string representation of the rendered button.
     *
     * @return rendered button markup
     */
    String render();

    /**
     * Simulates a click interaction and returns a description of the resulting action.
     *
     * @return click action description
     */
    String onClick();

    /**
     * Returns the button's display label.
     *
     * @return label text
     */
    String label();
}
