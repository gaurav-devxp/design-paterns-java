package dev.gaurav.patterns.behavioral.strategy;

import java.math.BigDecimal;
import java.util.List;

/**
 * Strategy interface in the Strategy pattern.
 *
 * <p><b>Pattern:</b> Strategy
 *
 * <p><b>Intent:</b> Define a family of algorithms, encapsulate each one, and make them
 * interchangeable. Strategy lets the algorithm vary independently from the clients that use it.
 *
 * <p><b>Problem it solves:</b> An e-commerce platform supports multiple discount models:
 * regular (no discount), percentage off, fixed amount off, and buy-one-get-one. Without Strategy
 * the {@link ShoppingCart} would contain a growing chain of {@code if/else} blocks checking
 * the active promotion type. Adding a new pricing model requires modifying the cart. With Strategy,
 * each model is a separate class; the cart holds a reference to the current strategy and delegates.
 *
 * <p><b>Key distinction from State:</b> State transitions are typically driven by the object
 * itself or the state classes. Strategy is chosen by the client and swapped without the context's
 * involvement. Strategies are generally unaware of each other.
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>Many related classes differ only in their behavior</li>
 *   <li>You need different variants of an algorithm</li>
 *   <li>An algorithm uses data the client should not know about</li>
 *   <li>A class defines many behaviors as multiple conditional statements</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Clients must be aware of different strategies to choose among them</li>
 *   <li>Adds extra classes even for algorithms that differ only slightly</li>
 * </ul>
 *
 * <p>Concrete strategies: {@link RegularPricingStrategy}, {@link PercentageDiscountStrategy},
 * {@link FixedDiscountStrategy}, {@link BuyOneGetOneFreeStrategy}.
 */
public interface PricingStrategy {

    /**
     * Calculates the final price for the given list of cart items.
     *
     * @param items the items in the cart (never null, may be empty)
     * @return the final total (never negative; 0 if cart is empty)
     */
    BigDecimal calculateTotal(List<CartItem> items);

    /**
     * A short description of this pricing strategy for display on receipts.
     *
     * @return strategy name (e.g., "20% off", "Buy One Get One Free")
     */
    String describe();
}
