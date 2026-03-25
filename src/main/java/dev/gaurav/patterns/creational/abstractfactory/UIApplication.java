package dev.gaurav.patterns.creational.abstractfactory;

import java.util.Objects;

/**
 * Client that uses the Abstract Factory to build a consistent UI.
 *
 * <p>The application does not know which concrete factory or product types it works with.
 * It receives a {@link UIComponentFactory} via its constructor (Dependency Injection),
 * and all UI components it creates will automatically belong to the same theme family.
 *
 * <p>Switching themes at runtime is as simple as passing a different factory — no conditional
 * logic, no product type checks, and no code changes inside this class.
 */
public final class UIApplication {

    private final UIComponentFactory factory;
    private final Button submitButton;
    private final TextField usernameField;
    private final TextField passwordField;
    private final Checkbox rememberMeCheckbox;

    /**
     * Constructs the application UI using the provided factory.
     * All components are created once and are guaranteed to be from the same theme family.
     *
     * @param factory the UI component factory (determines the theme)
     */
    public UIApplication(UIComponentFactory factory) {
        this.factory = Objects.requireNonNull(factory, "factory must not be null");
        this.submitButton = factory.createButton("Sign In");
        this.usernameField = factory.createTextField("Enter username");
        this.passwordField = factory.createTextField("Enter password");
        this.rememberMeCheckbox = factory.createCheckbox("Remember me", false);
    }

    /**
     * Assembles and returns a string representation of the full UI layout.
     *
     * @return the rendered UI as a multi-line string
     */
    public String buildUI() {
        return """
                ── %s Theme UI ──
                %s
                %s
                %s
                %s
                """.formatted(
                factory.getThemeName(),
                usernameField.render(),
                passwordField.render(),
                rememberMeCheckbox.render(),
                submitButton.render()
        );
    }

    public String getThemeName() {
        return factory.getThemeName();
    }

    public Button getSubmitButton() {
        return submitButton;
    }

    public TextField getUsernameField() {
        return usernameField;
    }

    public Checkbox getRememberMeCheckbox() {
        return rememberMeCheckbox;
    }
}
