package dev.gaurav.patterns.behavioral.strategy;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Context in the Strategy pattern — the shopping cart.
 *
 * <p>Delegates total calculation to the current {@link PricingStrategy}, which can be
 * swapped at runtime to apply promotions or revert to regular pricing.
 * The cart never knows the details of any discount calculation.
 */
public final class ShoppingCart {

    private final List<CartItem> items = new ArrayList<>();
    private PricingStrategy pricingStrategy;

    /**
     * Creates a cart with the given initial pricing strategy.
     *
     * @param pricingStrategy the initial strategy (must not be null)
     */
    public ShoppingCart(PricingStrategy pricingStrategy) {
        this.pricingStrategy = Objects.requireNonNull(pricingStrategy, "pricingStrategy must not be null");
    }

    /**
     * Swaps the pricing strategy at runtime.
     *
     * @param pricingStrategy the new strategy (must not be null)
     */
    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = Objects.requireNonNull(pricingStrategy, "pricingStrategy must not be null");
    }

    /**
     * Adds an item to the cart.
     *
     * @param item the item to add (must not be null)
     */
    public void addItem(CartItem item) {
        items.add(Objects.requireNonNull(item, "item must not be null"));
    }

    /**
     * Calculates the total using the active pricing strategy.
     *
     * @return the final total (never negative)
     */
    public BigDecimal total() {
        return pricingStrategy.calculateTotal(Collections.unmodifiableList(items));
    }

    /** @return the name of the currently active pricing strategy */
    public String activePricingStrategy() {
        return pricingStrategy.describe();
    }

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public int itemCount() {
        return items.size();
    }
}
