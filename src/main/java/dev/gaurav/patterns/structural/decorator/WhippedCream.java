package dev.gaurav.patterns.structural.decorator;

import java.math.BigDecimal;

/** Concrete Decorator — adds whipped cream to any beverage. */
public final class WhippedCream extends BeverageDecorator {

    private static final BigDecimal COST = new BigDecimal("0.50");

    public WhippedCream(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Whipped Cream";
    }

    @Override
    public BigDecimal getCost() {
        return super.getCost().add(COST);
    }
}
