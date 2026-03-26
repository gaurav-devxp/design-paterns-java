package dev.gaurav.patterns.structural.decorator;

import java.math.BigDecimal;

/**
 * Concrete Component — a shot of espresso.
 */
public final class Espresso implements Beverage {

    private static final BigDecimal BASE_COST = new BigDecimal("1.99");

    @Override
    public String getDescription() {
        return "Espresso";
    }

    @Override
    public BigDecimal getCost() {
        return BASE_COST;
    }
}
