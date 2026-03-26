package dev.gaurav.patterns.behavioral.strategy;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Immutable value object representing a single line item in a shopping cart.
 *
 * @param name      the product name
 * @param unitPrice the price per unit (must be positive)
 * @param quantity  the number of units (must be ≥ 1)
 */
public record CartItem(String name, BigDecimal unitPrice, int quantity) {

    public CartItem {
        Objects.requireNonNull(name, "name must not be null");
        Objects.requireNonNull(unitPrice, "unitPrice must not be null");
        if (unitPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("unitPrice must be positive");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("quantity must be >= 1");
        }
    }

    /** @return the total cost of this line item before any discount */
    public BigDecimal subtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
