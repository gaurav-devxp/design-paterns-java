package dev.gaurav.patterns.creational.factorymethod;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Factory Method pattern implementation: notification senders.
 */
@DisplayName("Factory Method: NotificationSender hierarchy")
class NotificationSenderTest {

    // ── EmailNotificationSender ───────────────────────────────────────────────

    @Test
    @DisplayName("EmailNotificationSender.createNotification() produces an EmailNotification")
    void emailSender_createNotification_shouldReturnEmailNotification() {
        var sender = new EmailNotificationSender("Weekly Digest");

        Notification notification = sender.createNotification("alice@example.com", "Hello, Alice!");

        assertInstanceOf(EmailNotification.class, notification);
    }

    @Test
    @DisplayName("EmailNotification has correct recipient, subject, and body")
    void emailSender_createNotification_shouldPopulateAllFields() {
        var sender = new EmailNotificationSender("Security Alert");

        EmailNotification email = (EmailNotification) sender.createNotification(
                "bob@example.com", "Your password was changed.");

        assertEquals("bob@example.com", email.recipient());
        assertEquals("Security Alert", email.subject());
        assertEquals("Your password was changed.", email.body());
    }

    @Test
    @DisplayName("EmailNotificationSender.send() completes without exception")
    void emailSender_send_shouldNotThrow() {
        var sender = new EmailNotificationSender("Notification");

        assertDoesNotThrow(() -> sender.send("user@example.com", "Welcome!"));
    }

    @Test
    @DisplayName("EmailNotification.formatMessage() contains expected tokens")
    void emailNotification_formatMessage_shouldContainKeyTokens() {
        var email = new EmailNotification("carol@example.com", "Hello", "World");

        String message = email.formatMessage();

        assertTrue(message.contains("EMAIL"));
        assertTrue(message.contains("carol@example.com"));
        assertTrue(message.contains("Hello"));
    }

    @Test
    @DisplayName("EmailNotification rejects invalid e-mail address")
    void emailNotification_shouldRejectInvalidEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> new EmailNotification("not-an-email", "subject", "body"));
    }

    // ── SmsNotificationSender ─────────────────────────────────────────────────

    @Test
    @DisplayName("SmsNotificationSender.createNotification() produces an SmsNotification")
    void smsSender_createNotification_shouldReturnSmsNotification() {
        var sender = new SmsNotificationSender();

        Notification notification = sender.createNotification("+14155552671", "Your OTP is 123456");

        assertInstanceOf(SmsNotification.class, notification);
    }

    @Test
    @DisplayName("SmsNotification has correct recipient and message")
    void smsSender_createNotification_shouldPopulateFields() {
        var sender = new SmsNotificationSender();

        SmsNotification sms = (SmsNotification) sender.createNotification(
                "+14155552671", "Your OTP is 123456");

        assertEquals("+14155552671", sms.recipient());
        assertEquals("Your OTP is 123456", sms.message());
    }

    @Test
    @DisplayName("SmsNotificationSender.send() completes without exception")
    void smsSender_send_shouldNotThrow() {
        assertDoesNotThrow(() -> new SmsNotificationSender().send("+14155552671", "Test"));
    }

    @Test
    @DisplayName("SmsNotification.formatMessage() contains SMS label and phone number")
    void smsNotification_formatMessage_shouldContainKeyTokens() {
        var sms = new SmsNotification("+14155552671", "Hello");

        String message = sms.formatMessage();

        assertTrue(message.contains("SMS"));
        assertTrue(message.contains("+14155552671"));
    }

    // ── PushNotificationSender ────────────────────────────────────────────────

    @Test
    @DisplayName("PushNotificationSender.createNotification() produces a PushNotification")
    void pushSender_createNotification_shouldReturnPushNotification() {
        var sender = new PushNotificationSender("Order Update");

        Notification notification = sender.createNotification("device-token-xyz", "Your order shipped!");

        assertInstanceOf(PushNotification.class, notification);
    }

    @Test
    @DisplayName("PushNotification has correct recipient, title, and body")
    void pushSender_createNotification_shouldPopulateFields() {
        var sender = new PushNotificationSender("New Message");

        PushNotification push = (PushNotification) sender.createNotification(
                "device-abc", "You have a message");

        assertEquals("device-abc", push.recipient());
        assertEquals("New Message", push.title());
        assertEquals("You have a message", push.body());
    }

    @Test
    @DisplayName("PushNotificationSender.send() completes without exception")
    void pushSender_send_shouldNotThrow() {
        assertDoesNotThrow(() -> new PushNotificationSender("Alert").send("token", "Body"));
    }

    // ── Pattern behaviour ─────────────────────────────────────────────────────

    @Test
    @DisplayName("Each sender creates a distinct Notification subtype — polymorphism via pattern switch")
    void eachSender_shouldProduceCorrectSubtype_verifiedWithSwitch() {
        NotificationSender[] senders = {
            new EmailNotificationSender("Subject"),
            new SmsNotificationSender(),
            new PushNotificationSender("Title")
        };
        String[] recipients = {"a@b.com", "+1234567890", "device-token"};
        Class<?>[] expectedTypes = {
            EmailNotification.class, SmsNotification.class, PushNotification.class
        };

        for (int i = 0; i < senders.length; i++) {
            Notification n = senders[i].createNotification(recipients[i], "content");

            // Exhaustive pattern match — requires no default because Notification is sealed
            String label = switch (n) {
                case EmailNotification e  -> "email";
                case SmsNotification  s  -> "sms";
                case PushNotification p  -> "push";
            };

            assertNotNull(label);
            assertInstanceOf(expectedTypes[i], n);
        }
    }
}
