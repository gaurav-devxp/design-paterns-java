package dev.gaurav.patterns.behavioral.strategy;

import java.math.BigDecimal;
import java.util.List;

/** Concrete Strategy — no discount; sums item subtotals. */
public final class RegularPricingStrategy implements PricingStrategy {

    @Override
    public BigDecimal calculateTotal(List<CartItem> items) {
        return items.stream()
                    .map(CartItem::subtotal)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public String describe() {
        return "Regular price (no discount)";
    }
}
