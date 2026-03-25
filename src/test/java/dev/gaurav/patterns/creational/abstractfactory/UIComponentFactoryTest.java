package dev.gaurav.patterns.creational.abstractfactory;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Abstract Factory pattern implementation: UI theme factories.
 */
@DisplayName("Abstract Factory: UIComponentFactory")
class UIComponentFactoryTest {

    // ── LightThemeFactory ─────────────────────────────────────────────────────

    @Nested
    @DisplayName("LightThemeFactory")
    class LightThemeFactoryTests {

        private final UIComponentFactory factory = new LightThemeFactory();

        @Test
        @DisplayName("getThemeName() returns 'Light'")
        void getThemeName_shouldReturnLight() {
            assertEquals("Light", factory.getThemeName());
        }

        @Test
        @DisplayName("createButton() returns a LightButton")
        void createButton_shouldReturnLightButton() {
            Button button = factory.createButton("OK");
            assertInstanceOf(LightButton.class, button);
        }

        @Test
        @DisplayName("createTextField() returns a LightTextField")
        void createTextField_shouldReturnLightTextField() {
            TextField field = factory.createTextField("Search...");
            assertInstanceOf(LightTextField.class, field);
        }

        @Test
        @DisplayName("createCheckbox() returns a LightCheckbox")
        void createCheckbox_shouldReturnLightCheckbox() {
            Checkbox checkbox = factory.createCheckbox("Accept terms", false);
            assertInstanceOf(LightCheckbox.class, checkbox);
        }

        @Test
        @DisplayName("LightButton render contains 'btn-light' CSS class")
        void lightButton_render_shouldContainLightClass() {
            Button button = factory.createButton("Submit");
            assertTrue(button.render().contains("btn-light"));
        }

        @Test
        @DisplayName("LightButton preserves the label")
        void lightButton_shouldPreserveLabel() {
            Button button = factory.createButton("Cancel");
            assertEquals("Cancel", button.label());
        }

        @Test
        @DisplayName("LightCheckbox initially unchecked when specified")
        void lightCheckbox_shouldStartUnchecked() {
            Checkbox checkbox = factory.createCheckbox("Remember me", false);
            assertFalse(checkbox.isChecked());
        }

        @Test
        @DisplayName("LightCheckbox initially checked when specified")
        void lightCheckbox_shouldStartChecked() {
            Checkbox checkbox = factory.createCheckbox("Enable notifications", true);
            assertTrue(checkbox.isChecked());
        }
    }

    // ── DarkThemeFactory ──────────────────────────────────────────────────────

    @Nested
    @DisplayName("DarkThemeFactory")
    class DarkThemeFactoryTests {

        private final UIComponentFactory factory = new DarkThemeFactory();

        @Test
        @DisplayName("getThemeName() returns 'Dark'")
        void getThemeName_shouldReturnDark() {
            assertEquals("Dark", factory.getThemeName());
        }

        @Test
        @DisplayName("createButton() returns a DarkButton")
        void createButton_shouldReturnDarkButton() {
            Button button = factory.createButton("OK");
            assertInstanceOf(DarkButton.class, button);
        }

        @Test
        @DisplayName("createTextField() returns a DarkTextField")
        void createTextField_shouldReturnDarkTextField() {
            TextField field = factory.createTextField("Search...");
            assertInstanceOf(DarkTextField.class, field);
        }

        @Test
        @DisplayName("createCheckbox() returns a DarkCheckbox")
        void createCheckbox_shouldReturnDarkCheckbox() {
            Checkbox checkbox = factory.createCheckbox("Accept terms", false);
            assertInstanceOf(DarkCheckbox.class, checkbox);
        }

        @Test
        @DisplayName("DarkButton render contains 'btn-dark' CSS class")
        void darkButton_render_shouldContainDarkClass() {
            Button button = factory.createButton("Submit");
            assertTrue(button.render().contains("btn-dark"));
        }
    }

    // ── Product family consistency ────────────────────────────────────────────

    @Nested
    @DisplayName("Product family consistency")
    class FamilyConsistencyTests {

        @Test
        @DisplayName("Light and Dark factories produce different Button types")
        void factories_shouldProduceDifferentButtonTypes() {
            Button lightBtn = new LightThemeFactory().createButton("A");
            Button darkBtn  = new DarkThemeFactory().createButton("A");

            assertNotEquals(lightBtn.getClass(), darkBtn.getClass());
        }

        @Test
        @DisplayName("Light and Dark buttons render with different CSS classes")
        void factories_shouldProduceDifferentRendering() {
            String lightRender = new LightThemeFactory().createButton("X").render();
            String darkRender  = new DarkThemeFactory().createButton("X").render();

            assertNotEquals(lightRender, darkRender);
        }

        @Test
        @DisplayName("Buttons from both themes have the same label")
        void factories_buttonsShouldShareSameLabel() {
            Button lightBtn = new LightThemeFactory().createButton("Login");
            Button darkBtn  = new DarkThemeFactory().createButton("Login");

            assertEquals(lightBtn.label(), darkBtn.label());
        }
    }

    // ── UIApplication (client) ────────────────────────────────────────────────

    @Nested
    @DisplayName("UIApplication client")
    class UIApplicationTests {

        @Test
        @DisplayName("UIApplication with LightThemeFactory reports Light theme")
        void uiApplication_shouldReportCorrectLightTheme() {
            var app = new UIApplication(new LightThemeFactory());
            assertEquals("Light", app.getThemeName());
        }

        @Test
        @DisplayName("UIApplication with DarkThemeFactory reports Dark theme")
        void uiApplication_shouldReportCorrectDarkTheme() {
            var app = new UIApplication(new DarkThemeFactory());
            assertEquals("Dark", app.getThemeName());
        }

        @Test
        @DisplayName("buildUI() output contains the theme name")
        void buildUI_shouldContainThemeName() {
            var app = new UIApplication(new LightThemeFactory());
            assertTrue(app.buildUI().contains("Light"));
        }

        @Test
        @DisplayName("UIApplication exposes LightButton for LightThemeFactory")
        void uiApplication_lightFactory_shouldExposeLightButton() {
            var app = new UIApplication(new LightThemeFactory());
            assertInstanceOf(LightButton.class, app.getSubmitButton());
        }

        @Test
        @DisplayName("UIApplication exposes DarkButton for DarkThemeFactory")
        void uiApplication_darkFactory_shouldExposeDarkButton() {
            var app = new UIApplication(new DarkThemeFactory());
            assertInstanceOf(DarkButton.class, app.getSubmitButton());
        }

        @Test
        @DisplayName("UIApplication constructor rejects null factory")
        void uiApplication_shouldRejectNullFactory() {
            assertThrows(NullPointerException.class, () -> new UIApplication(null));
        }
    }
}
