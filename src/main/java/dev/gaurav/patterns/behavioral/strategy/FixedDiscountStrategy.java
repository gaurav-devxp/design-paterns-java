package dev.gaurav.patterns.behavioral.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

/**
 * Concrete Strategy — subtracts a fixed monetary amount from the cart total.
 * The total is floored at $0.00 (cannot go negative).
 */
public final class FixedDiscountStrategy implements PricingStrategy {

    private final BigDecimal discountAmount;

    /**
     * @param discountAmount the amount to deduct (must be positive)
     */
    public FixedDiscountStrategy(BigDecimal discountAmount) {
        Objects.requireNonNull(discountAmount, "discountAmount must not be null");
        if (discountAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("discountAmount must be positive");
        }
        this.discountAmount = discountAmount;
    }

    @Override
    public BigDecimal calculateTotal(List<CartItem> items) {
        BigDecimal subtotal = items.stream()
                                   .map(CartItem::subtotal)
                                   .reduce(BigDecimal.ZERO, BigDecimal::add);
        return subtotal.subtract(discountAmount).max(BigDecimal.ZERO)
                       .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String describe() {
        return "$%.2f off".formatted(discountAmount);
    }
}
