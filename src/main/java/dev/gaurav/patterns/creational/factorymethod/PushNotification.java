package dev.gaurav.patterns.creational.factorymethod;

import java.util.Objects;

/**
 * Concrete product: a mobile push notification.
 *
 * @param recipient   the device token or topic identifier
 * @param title       the notification title displayed on the device
 * @param body        the notification body text
 */
public record PushNotification(String recipient, String title, String body)
        implements Notification {

    public PushNotification {
        Objects.requireNonNull(recipient, "recipient must not be null");
        Objects.requireNonNull(title, "title must not be null");
        Objects.requireNonNull(body, "body must not be null");
        if (recipient.isBlank()) throw new IllegalArgumentException("recipient must not be blank");
    }

    @Override
    public String content() {
        return body;
    }

    @Override
    public String formatMessage() {
        return "PUSH | To: %s | Title: %s | Body: %s".formatted(recipient, title, body);
    }
}
