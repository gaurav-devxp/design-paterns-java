package dev.gaurav.patterns.creational.abstractfactory;

/**
 * Concrete Factory: produces a family of Light-themed UI components.
 *
 * <p>All components returned by this factory are visually consistent with the Light theme
 * (white backgrounds, dark text, soft borders). The client receives a complete, consistent
 * set of components without knowing their concrete types.
 */
public final class LightThemeFactory implements UIComponentFactory {

    @Override
    public Button createButton(String label) {
        return new LightButton(label);
    }

    @Override
    public TextField createTextField(String placeholder) {
        return new LightTextField(placeholder);
    }

    @Override
    public Checkbox createCheckbox(String label, boolean initiallyChecked) {
        return new LightCheckbox(label, initiallyChecked);
    }

    @Override
    public String getThemeName() {
        return "Light";
    }
}
