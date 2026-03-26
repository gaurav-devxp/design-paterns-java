package dev.gaurav.patterns.structural.decorator;

import java.math.BigDecimal;

/**
 * Concrete Component — a dark-roast coffee.
 */
public final class DarkRoast implements Beverage {

    private static final BigDecimal BASE_COST = new BigDecimal("0.99");

    @Override
    public String getDescription() {
        return "Dark Roast Coffee";
    }

    @Override
    public BigDecimal getCost() {
        return BASE_COST;
    }
}
