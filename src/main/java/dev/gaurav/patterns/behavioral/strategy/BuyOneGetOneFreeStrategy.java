package dev.gaurav.patterns.behavioral.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * Concrete Strategy — for each item, every second unit of the same product is free.
 *
 * <p>Example: 4 units at $10 each → pay for 2 units → $20.
 * Implemented by charging {@code ceil(quantity / 2)} units for each line item.
 */
public final class BuyOneGetOneFreeStrategy implements PricingStrategy {

    @Override
    public BigDecimal calculateTotal(List<CartItem> items) {
        BigDecimal total = BigDecimal.ZERO;
        for (CartItem item : items) {
            int payableUnits = (int) Math.ceil(item.quantity() / 2.0);
            total = total.add(item.unitPrice().multiply(BigDecimal.valueOf(payableUnits)));
        }
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String describe() {
        return "Buy One Get One Free";
    }
}
