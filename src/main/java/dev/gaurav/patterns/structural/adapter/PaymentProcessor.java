package dev.gaurav.patterns.structural.adapter;

import java.math.BigDecimal;

/**
 * Target interface expected by modern client code.
 *
 * <p><b>Pattern:</b> Adapter (Target)
 *
 * <p><b>Intent:</b> Convert the interface of a class into another interface that clients expect.
 * Adapter lets classes work together that could not otherwise because of incompatible interfaces.
 *
 * <p><b>Problem it solves:</b> You have existing client code that relies on this clean, modern
 * API. However, the actual payment infrastructure uses a legacy gateway ({@link LegacyPaymentGateway})
 * whose interface is entirely different — it speaks in integer cents, uses positional parameters
 * in a different order, and returns raw status codes. Rewriting the legacy gateway is risky and
 * expensive; the Adapter lets us wrap it instead.
 *
 * <p><b>Variants:</b>
 * <ul>
 *   <li><b>Object Adapter</b> (used here) — the adapter holds a reference to the adaptee and
 *       delegates. Works with any adaptee subclass; preferred in Java because multiple
 *       inheritance of classes is not supported.</li>
 *   <li><b>Class Adapter</b> — the adapter extends the adaptee class. Possible in languages
 *       that allow multiple inheritance (C++). Not idiomatic Java.</li>
 * </ul>
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>You want to use an existing class but its interface does not match what you need</li>
 *   <li>You want to create a reusable class that cooperates with classes that don't have
 *       compatible interfaces</li>
 *   <li>You need to use several existing subclasses but it is impractical to adapt their
 *       interface by subclassing each one</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Adds a layer of indirection — slightly harder to trace calls during debugging</li>
 *   <li>May need to adapt multiple interfaces if the adaptee has many methods</li>
 *   <li>The adapter cannot change the semantics of the adaptee, only its interface</li>
 * </ul>
 */
public interface PaymentProcessor {

    /**
     * Processes a payment for a given amount and currency.
     *
     * @param amount   the payment amount (must be positive)
     * @param currency the ISO 4217 currency code (e.g., "USD", "EUR")
     * @return a {@link PaymentResult} describing the outcome
     * @throws IllegalArgumentException if amount is null, non-positive, or currency is blank
     */
    PaymentResult processPayment(BigDecimal amount, String currency);

    /**
     * Refunds a previously processed transaction.
     *
     * @param transactionId the ID returned by a prior successful {@link #processPayment} call
     * @param amount        the amount to refund (must not exceed the original charge)
     * @return a {@link PaymentResult} describing the outcome
     */
    PaymentResult refund(String transactionId, BigDecimal amount);
}
