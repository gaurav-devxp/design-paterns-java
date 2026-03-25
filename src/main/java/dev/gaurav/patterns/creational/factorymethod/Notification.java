package dev.gaurav.patterns.creational.factorymethod;

/**
 * Abstract product interface in the Factory Method pattern.
 *
 * <p>A {@code sealed} interface restricts which classes may implement it, making the hierarchy
 * exhaustive and enabling complete switch expressions without a default branch.
 *
 * <p>Permitted subtypes: {@link EmailNotification}, {@link SmsNotification}, {@link PushNotification}.
 */
public sealed interface Notification
        permits EmailNotification, SmsNotification, PushNotification {

    /**
     * The destination of this notification (e-mail address, phone number, device token, etc.).
     *
     * @return recipient identifier
     */
    String recipient();

    /**
     * The primary content body of the notification.
     *
     * @return notification body text
     */
    String content();

    /**
     * Returns a human-readable formatted representation of this notification,
     * suitable for logging or display.
     *
     * @return formatted notification string
     */
    String formatMessage();
}
