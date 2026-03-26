package dev.gaurav.patterns.behavioral.templatemethod;

import java.util.Optional;

/**
 * Concrete Class — prepares a cup of filtered coffee.
 *
 * <p>Drips through a coffee filter and optionally adds milk and sugar.
 */
public final class CoffeeMaker extends HotBeverageMaker {

    private final boolean withMilkAndSugar;

    public CoffeeMaker(boolean withMilkAndSugar) {
        this.withMilkAndSugar = withMilkAndSugar;
    }

    @Override
    protected String brew() {
        return "Dripping coffee through filter";
    }

    @Override
    protected Optional<String> addCondiments() {
        return withMilkAndSugar ? Optional.of("Adding milk and sugar") : Optional.empty();
    }

    @Override
    public String getBeverageName() {
        return "Coffee";
    }
}
