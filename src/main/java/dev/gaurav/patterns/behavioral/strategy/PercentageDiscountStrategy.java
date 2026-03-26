package dev.gaurav.patterns.behavioral.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * Concrete Strategy — deducts a percentage from the cart total.
 *
 * <p>For example, a 20% discount reduces a $100 cart to $80.
 */
public final class PercentageDiscountStrategy implements PricingStrategy {

    private final BigDecimal discountPercent;   // e.g., 20 for 20%

    /**
     * @param discountPercent the percentage to deduct (0 ≤ percent ≤ 100)
     */
    public PercentageDiscountStrategy(BigDecimal discountPercent) {
        if (discountPercent == null || discountPercent.compareTo(BigDecimal.ZERO) < 0
                || discountPercent.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("discountPercent must be in [0, 100]");
        }
        this.discountPercent = discountPercent;
    }

    @Override
    public BigDecimal calculateTotal(List<CartItem> items) {
        BigDecimal subtotal = items.stream()
                                   .map(CartItem::subtotal)
                                   .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal multiplier = BigDecimal.ONE.subtract(
                discountPercent.divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP));
        return subtotal.multiply(multiplier).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String describe() {
        return "%s%% discount".formatted(discountPercent.stripTrailingZeros().toPlainString());
    }
}
