package dev.gaurav.patterns.structural.decorator;

import java.math.BigDecimal;

/** Concrete Decorator — adds vanilla syrup to any beverage. */
public final class Vanilla extends BeverageDecorator {

    private static final BigDecimal COST = new BigDecimal("0.35");

    public Vanilla(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Vanilla";
    }

    @Override
    public BigDecimal getCost() {
        return super.getCost().add(COST);
    }
}
