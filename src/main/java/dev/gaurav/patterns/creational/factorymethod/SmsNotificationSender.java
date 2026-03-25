package dev.gaurav.patterns.creational.factorymethod;

/**
 * Concrete Creator that produces {@link SmsNotification} instances.
 *
 * <p>SMS has no concept of a subject; the factory method maps the recipient and content
 * directly to an {@link SmsNotification} record.
 */
public final class SmsNotificationSender extends NotificationSender {

    /**
     * Factory Method implementation — creates an {@link SmsNotification}.
     *
     * @param recipient the destination phone number
     * @param content   the SMS message text
     * @return a new {@link SmsNotification}
     */
    @Override
    public Notification createNotification(String recipient, String content) {
        return new SmsNotification(recipient, content);
    }
}
