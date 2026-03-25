package dev.gaurav.patterns.creational.abstractfactory;

/**
 * Concrete Factory: produces a family of Dark-themed UI components.
 *
 * <p>All components returned by this factory are visually consistent with the Dark theme
 * (dark backgrounds, light text, high-contrast borders).
 */
public final class DarkThemeFactory implements UIComponentFactory {

    @Override
    public Button createButton(String label) {
        return new DarkButton(label);
    }

    @Override
    public TextField createTextField(String placeholder) {
        return new DarkTextField(placeholder);
    }

    @Override
    public Checkbox createCheckbox(String label, boolean initiallyChecked) {
        return new DarkCheckbox(label, initiallyChecked);
    }

    @Override
    public String getThemeName() {
        return "Dark";
    }
}
