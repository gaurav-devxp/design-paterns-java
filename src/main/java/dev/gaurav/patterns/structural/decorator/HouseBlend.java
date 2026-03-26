package dev.gaurav.patterns.structural.decorator;

import java.math.BigDecimal;

/**
 * Concrete Component — a house-blend drip coffee.
 */
public final class HouseBlend implements Beverage {

    private static final BigDecimal BASE_COST = new BigDecimal("0.89");

    @Override
    public String getDescription() {
        return "House Blend Coffee";
    }

    @Override
    public BigDecimal getCost() {
        return BASE_COST;
    }
}
