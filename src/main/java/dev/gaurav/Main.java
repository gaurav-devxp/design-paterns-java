package dev.gaurav;

import dev.gaurav.patterns.creational.abstractfactory.DarkThemeFactory;
import dev.gaurav.patterns.creational.abstractfactory.LightThemeFactory;
import dev.gaurav.patterns.creational.abstractfactory.UIApplication;
import dev.gaurav.patterns.creational.builder.HttpMethod;
import dev.gaurav.patterns.creational.builder.HttpRequest;
import dev.gaurav.patterns.creational.factorymethod.EmailNotificationSender;
import dev.gaurav.patterns.creational.factorymethod.PushNotificationSender;
import dev.gaurav.patterns.creational.factorymethod.SmsNotificationSender;
import dev.gaurav.patterns.creational.prototype.Archer;
import dev.gaurav.patterns.creational.prototype.CharacterPrototypeRegistry;
import dev.gaurav.patterns.creational.prototype.GameCharacter;
import dev.gaurav.patterns.creational.prototype.Mage;
import dev.gaurav.patterns.creational.prototype.Warrior;
import dev.gaurav.patterns.creational.singleton.ConfigurationManager;

import java.time.Duration;

/**
 * Entry point demonstrating all five Gang of Four Creational Design Patterns.
 *
 * <p>Run this class to see each pattern in action with a realistic example.
 */
public class Main {

    public static void main(String[] args) {
        printHeader("GoF Creational Design Patterns — Java 21 Reference Implementation");

        demonstrateSingleton();
        demonstrateFactoryMethod();
        demonstrateAbstractFactory();
        demonstrateBuilder();
        demonstratePrototype();
    }

    // ── 1. Singleton ──────────────────────────────────────────────────────────

    private static void demonstrateSingleton() {
        printSection("1. SINGLETON — ConfigurationManager");
        System.out.println("Intent: Ensure a class has only one instance and provide a global access point.");
        System.out.println();

        ConfigurationManager config = ConfigurationManager.getInstance();
        System.out.println("  App name    : " + config.getProperty("app.name"));
        System.out.println("  Version     : " + config.getProperty("app.version"));
        System.out.println("  Environment : " + config.getProperty("app.environment"));

        config.setProperty("feature.dark-mode", "enabled");
        System.out.println("  Dark mode   : " + config.getProperty("feature.dark-mode"));

        // Verify both variables point to the same instance
        ConfigurationManager another = ConfigurationManager.getInstance();
        System.out.println("  Same instance? " + (config == another));
    }

    // ── 2. Factory Method ─────────────────────────────────────────────────────

    private static void demonstrateFactoryMethod() {
        printSection("2. FACTORY METHOD — NotificationSender");
        System.out.println("Intent: Let subclasses decide which class to instantiate.");
        System.out.println();

        var senders = java.util.List.of(
                new EmailNotificationSender("Account Alert"),
                new SmsNotificationSender(),
                new PushNotificationSender("App Notification")
        );
        var recipients = java.util.List.of(
                "user@example.com", "+14155552671", "device-token-abc123"
        );

        for (int i = 0; i < senders.size(); i++) {
            var notification = senders.get(i).createNotification(recipients.get(i), "Your account requires attention.");
            System.out.println("  " + notification.formatMessage());
        }
    }

    // ── 3. Abstract Factory ───────────────────────────────────────────────────

    private static void demonstrateAbstractFactory() {
        printSection("3. ABSTRACT FACTORY — UIComponentFactory (Light / Dark themes)");
        System.out.println("Intent: Create families of related objects without specifying concrete classes.");
        System.out.println();

        var lightApp = new UIApplication(new LightThemeFactory());
        var darkApp  = new UIApplication(new DarkThemeFactory());

        System.out.println("  Light theme button : " + lightApp.getSubmitButton().render());
        System.out.println("  Dark theme button  : " + darkApp.getSubmitButton().render());
        System.out.println();
        System.out.println("  --- Light Theme Login Form ---");
        System.out.print(lightApp.buildUI().indent(2));
    }

    // ── 4. Builder ────────────────────────────────────────────────────────────

    private static void demonstrateBuilder() {
        printSection("4. BUILDER — HttpRequest");
        System.out.println("Intent: Separate complex object construction from its representation.");
        System.out.println();

        HttpRequest getRequest = new HttpRequest.Builder("https://api.example.com/users", HttpMethod.GET)
                .header("Authorization", "Bearer eyJhbGciOiJIUzI1NiJ9")
                .header("Accept", "application/json")
                .queryParam("page", "1")
                .queryParam("size", "20")
                .timeout(Duration.ofSeconds(10))
                .build();

        System.out.println("  GET request  : " + getRequest);

        HttpRequest postRequest = new HttpRequest.Builder("https://api.example.com/users", HttpMethod.POST)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer eyJhbGciOiJIUzI1NiJ9")
                .body("{\"name\": \"Alice\", \"email\": \"alice@example.com\"}")
                .timeout(Duration.ofSeconds(5))
                .followRedirects(false)
                .build();

        System.out.println("  POST request : " + postRequest);
    }

    // ── 5. Prototype ──────────────────────────────────────────────────────────

    private static void demonstratePrototype() {
        printSection("5. PROTOTYPE — GameCharacter registry");
        System.out.println("Intent: Create objects by cloning a prototypical instance.");
        System.out.println();

        // Register archetypes once (expensive setup done here, not on every spawn)
        CharacterPrototypeRegistry registry = new CharacterPrototypeRegistry();
        registry.register("warrior", new Warrior("Warrior Archetype"));
        registry.register("mage",    new Mage("Mage Archetype"));
        registry.register("archer",  new Archer("Archer Archetype"));

        // Spawn instances cheaply via cloning
        GameCharacter hero1 = registry.getClone("warrior");
        hero1.setName("Aragorn");
        hero1.addToInventory("Andúril");
        hero1.addToInventory("Shield of Gondor");

        GameCharacter hero2 = registry.getClone("mage");
        hero2.setName("Gandalf");
        hero2.addToInventory("Staff of Power");

        GameCharacter hero3 = registry.getClone("archer");
        hero3.setName("Legolas");
        hero3.addToInventory("Bow of the Galadhrim");

        System.out.println("  " + hero1);
        System.out.println("  " + hero2);
        System.out.println("  " + hero3);
        System.out.println();
        System.out.println("  Registered keys: " + registry.getRegisteredKeys());
    }

    // ── Utilities ─────────────────────────────────────────────────────────────

    private static void printHeader(String title) {
        String line = "═".repeat(title.length() + 4);
        System.out.println();
        System.out.println("╔" + line + "╗");
        System.out.println("║  " + title + "  ║");
        System.out.println("╚" + line + "╝");
        System.out.println();
    }

    private static void printSection(String title) {
        System.out.println();
        System.out.println("┌─ " + title + " " + "─".repeat(Math.max(0, 70 - title.length())) + "┐");
        System.out.println();
    }
}
