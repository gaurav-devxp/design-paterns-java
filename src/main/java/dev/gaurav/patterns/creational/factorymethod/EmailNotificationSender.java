package dev.gaurav.patterns.creational.factorymethod;

import java.util.Objects;

/**
 * Concrete Creator that produces {@link EmailNotification} instances.
 *
 * <p>Overrides the factory method to create e-mail notifications using a configurable
 * default subject line. The {@code send()} algorithm inherited from {@link NotificationSender}
 * is reused unchanged.
 */
public final class EmailNotificationSender extends NotificationSender {

    private final String defaultSubject;

    /**
     * Creates an {@code EmailNotificationSender} with the given default subject.
     *
     * @param defaultSubject the subject line applied to every notification this sender creates
     */
    public EmailNotificationSender(String defaultSubject) {
        this.defaultSubject = Objects.requireNonNull(defaultSubject, "defaultSubject must not be null");
    }

    /**
     * Factory Method implementation — creates an {@link EmailNotification}.
     *
     * @param recipient the destination e-mail address
     * @param content   the e-mail body
     * @return a new {@link EmailNotification}
     */
    @Override
    public Notification createNotification(String recipient, String content) {
        return new EmailNotification(recipient, defaultSubject, content);
    }

    public String getDefaultSubject() {
        return defaultSubject;
    }
}
