package dev.gaurav.patterns.creational.abstractfactory;

/**
 * Abstract Factory interface for creating families of related UI components.
 *
 * <p><b>Pattern:</b> Abstract Factory
 *
 * <p><b>Intent:</b> Provide an interface for creating families of related or dependent objects
 * without specifying their concrete classes.
 *
 * <p><b>Key distinction from Factory Method:</b>
 * <ul>
 *   <li>Factory Method creates <em>one</em> product via a single factory method in an
 *       inheritance hierarchy.</li>
 *   <li>Abstract Factory creates <em>families</em> of related products via multiple factory
 *       methods in an object, enabling consistent product families (e.g., all Light-themed or
 *       all Dark-themed components).</li>
 * </ul>
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>A system must be independent of how its products are created, composed, and represented</li>
 *   <li>A system must be configured with one of multiple families of products</li>
 *   <li>A family of related product objects is designed to be used together and you need to
 *       enforce this constraint</li>
 * </ul>
 *
 * <p>Concrete implementations: {@link dev.gaurav.patterns.creational.abstractfactory.LightThemeFactory},
 * {@link dev.gaurav.patterns.creational.abstractfactory.DarkThemeFactory}.
 */
public interface UIComponentFactory {

    /**
     * Creates a theme-consistent button.
     *
     * @param label the text displayed on the button
     * @return a new {@link Button} instance matching this factory's theme
     */
    Button createButton(String label);

    /**
     * Creates a theme-consistent text input field.
     *
     * @param placeholder the placeholder text shown when the field is empty
     * @return a new {@link TextField} instance matching this factory's theme
     */
    TextField createTextField(String placeholder);

    /**
     * Creates a theme-consistent checkbox.
     *
     * @param label           the text label next to the checkbox
     * @param initiallyChecked whether the checkbox starts in a checked state
     * @return a new {@link Checkbox} instance matching this factory's theme
     */
    Checkbox createCheckbox(String label, boolean initiallyChecked);

    /**
     * Returns the human-readable name of the theme this factory produces.
     *
     * @return theme name (e.g., "Light", "Dark")
     */
    String getThemeName();
}
