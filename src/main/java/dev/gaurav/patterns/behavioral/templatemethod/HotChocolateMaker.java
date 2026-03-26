package dev.gaurav.patterns.behavioral.templatemethod;

import java.util.Optional;

/**
 * Concrete Class — prepares a mug of hot chocolate.
 *
 * <p>Dissolves chocolate powder and always adds whipped cream on top.
 */
public final class HotChocolateMaker extends HotBeverageMaker {

    @Override
    protected String brew() {
        return "Dissolving chocolate powder and stirring";
    }

    @Override
    protected Optional<String> addCondiments() {
        return Optional.of("Adding whipped cream and cocoa dusting");
    }

    @Override
    public String getBeverageName() {
        return "Hot Chocolate";
    }
}
