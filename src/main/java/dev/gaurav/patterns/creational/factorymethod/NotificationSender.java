package dev.gaurav.patterns.creational.factorymethod;

/**
 * Abstract Creator in the Factory Method pattern.
 *
 * <p><b>Pattern:</b> Factory Method
 *
 * <p><b>Intent:</b> Define an interface for creating an object, but let subclasses decide which
 * class to instantiate. Factory Method lets a class defer instantiation to subclasses.
 *
 * <p>The {@link #createNotification(String, String)} method is the <em>factory method</em>.
 * Subclasses override it to produce a {@link Notification} of their specific type.
 * The concrete method {@link #send(String, String)} defines the algorithm that <em>uses</em>
 * the product — it calls the factory method rather than instantiating a product directly.
 * This decouples the algorithm from the specific product type.
 *
 * <p><b>Why not a simple static factory?</b> A static factory cannot be overridden; the Factory
 * Method pattern allows new product variants to be added simply by creating a new subclass,
 * without modifying any existing code (Open/Closed Principle).
 */
public abstract class NotificationSender {

    /**
     * The Factory Method. Subclasses override this to instantiate the appropriate
     * {@link Notification} type.
     *
     * @param recipient the notification destination (e-mail, phone number, device token, etc.)
     * @param content   the primary content body
     * @return a new {@link Notification} instance appropriate for this sender
     */
    public abstract Notification createNotification(String recipient, String content);

    /**
     * Sends a notification to a recipient. This method is the algorithm that uses
     * the product returned by the factory method — it is not overridden by subclasses.
     *
     * @param recipient the notification destination
     * @param content   the content to send
     */
    public final void send(String recipient, String content) {
        Notification notification = createNotification(recipient, content);
        validate(notification);
        deliver(notification);
    }

    private void validate(Notification notification) {
        if (notification == null) {
            throw new IllegalStateException("createNotification() must not return null");
        }
    }

    /**
     * Simulates the actual delivery mechanism. In production this would invoke
     * an SMTP client, an SMS gateway, or a push notification service.
     *
     * @param notification the notification to deliver
     */
    protected void deliver(Notification notification) {
        System.out.println("[SENDER] Delivering: " + notification.formatMessage());
    }
}
