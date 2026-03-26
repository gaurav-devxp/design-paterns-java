package dev.gaurav.patterns.structural.adapter;

/**
 * Immutable value object representing the outcome of a payment operation.
 *
 * <p>Using a Java 21 {@code record} enforces immutability and eliminates boilerplate.
 *
 * @param success       {@code true} if the payment was processed successfully
 * @param transactionId a unique identifier for the transaction (empty string on failure)
 * @param message       a human-readable status or error message
 */
public record PaymentResult(boolean success, String transactionId, String message) {

    /** Convenience factory for a successful result. */
    public static PaymentResult success(String transactionId) {
        return new PaymentResult(true, transactionId, "Payment processed successfully");
    }

    /** Convenience factory for a failed result. */
    public static PaymentResult failure(String reason) {
        return new PaymentResult(false, "", reason);
    }
}
