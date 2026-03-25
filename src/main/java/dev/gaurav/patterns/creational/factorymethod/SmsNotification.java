package dev.gaurav.patterns.creational.factorymethod;

import java.util.Objects;

/**
 * Concrete product: an SMS (Short Message Service) notification.
 *
 * @param recipient the destination phone number (E.164 format recommended, e.g. "+14155552671")
 * @param message   the SMS text (typically ≤ 160 characters for a single segment)
 */
public record SmsNotification(String recipient, String message) implements Notification {

    public SmsNotification {
        Objects.requireNonNull(recipient, "recipient must not be null");
        Objects.requireNonNull(message, "message must not be null");
        if (recipient.isBlank()) throw new IllegalArgumentException("recipient must not be blank");
    }

    @Override
    public String content() {
        return message;
    }

    @Override
    public String formatMessage() {
        return "SMS | To: %s | Message: %s".formatted(recipient, message);
    }
}
