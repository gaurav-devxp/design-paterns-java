package dev.gaurav.patterns.structural.decorator;

import java.math.BigDecimal;

/** Concrete Decorator — adds steamed milk to any beverage. */
public final class Milk extends BeverageDecorator {

    private static final BigDecimal COST = new BigDecimal("0.25");

    public Milk(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Milk";
    }

    @Override
    public BigDecimal getCost() {
        return super.getCost().add(COST);
    }
}
