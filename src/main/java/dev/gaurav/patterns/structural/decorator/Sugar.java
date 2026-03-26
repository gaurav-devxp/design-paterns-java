package dev.gaurav.patterns.structural.decorator;

import java.math.BigDecimal;

/** Concrete Decorator — adds sugar to any beverage. */
public final class Sugar extends BeverageDecorator {

    private static final BigDecimal COST = new BigDecimal("0.10");

    public Sugar(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Sugar";
    }

    @Override
    public BigDecimal getCost() {
        return super.getCost().add(COST);
    }
}
