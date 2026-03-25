package dev.gaurav.patterns.creational.factorymethod;

import java.util.Objects;

/**
 * Concrete product: an e-mail notification.
 *
 * <p>Implemented as a {@code record} because notification objects are immutable value types —
 * they carry data and have no mutable state. Records automatically provide canonical constructors,
 * accessors, {@code equals}, {@code hashCode}, and {@code toString}.
 *
 * @param recipient the destination e-mail address
 * @param subject   the e-mail subject line
 * @param body      the e-mail body text
 */
public record EmailNotification(String recipient, String subject, String body)
        implements Notification {

    public EmailNotification {
        Objects.requireNonNull(recipient, "recipient must not be null");
        Objects.requireNonNull(subject, "subject must not be null");
        Objects.requireNonNull(body, "body must not be null");
        if (recipient.isBlank()) throw new IllegalArgumentException("recipient must not be blank");
        if (!recipient.contains("@")) throw new IllegalArgumentException("recipient must be a valid e-mail address");
    }

    @Override
    public String content() {
        return body;
    }

    @Override
    public String formatMessage() {
        return "EMAIL | To: %s | Subject: %s | Body: %s".formatted(recipient, subject, body);
    }
}
