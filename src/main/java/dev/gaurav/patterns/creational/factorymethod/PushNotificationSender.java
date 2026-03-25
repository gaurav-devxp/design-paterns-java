package dev.gaurav.patterns.creational.factorymethod;

import java.util.Objects;

/**
 * Concrete Creator that produces {@link PushNotification} instances.
 *
 * <p>Uses a configurable default title applied to all push notifications created by this sender.
 */
public final class PushNotificationSender extends NotificationSender {

    private final String defaultTitle;

    /**
     * Creates a {@code PushNotificationSender} with the given default title.
     *
     * @param defaultTitle the notification title shown on the device lock screen
     */
    public PushNotificationSender(String defaultTitle) {
        this.defaultTitle = Objects.requireNonNull(defaultTitle, "defaultTitle must not be null");
    }

    /**
     * Factory Method implementation — creates a {@link PushNotification}.
     *
     * @param recipient the device token or topic identifier
     * @param content   the notification body text
     * @return a new {@link PushNotification}
     */
    @Override
    public Notification createNotification(String recipient, String content) {
        return new PushNotification(recipient, defaultTitle, content);
    }

    public String getDefaultTitle() {
        return defaultTitle;
    }
}
