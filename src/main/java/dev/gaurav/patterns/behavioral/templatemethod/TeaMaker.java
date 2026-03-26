package dev.gaurav.patterns.behavioral.templatemethod;

import java.util.Optional;

/**
 * Concrete Class — prepares a cup of tea.
 *
 * <p>Steeps the tea bag and optionally adds lemon.
 */
public final class TeaMaker extends HotBeverageMaker {

    private final boolean withLemon;

    public TeaMaker(boolean withLemon) {
        this.withLemon = withLemon;
    }

    @Override
    protected String brew() {
        return "Steeping the tea bag for 3 minutes";
    }

    @Override
    protected Optional<String> addCondiments() {
        return withLemon ? Optional.of("Adding a slice of lemon") : Optional.empty();
    }

    @Override
    public String getBeverageName() {
        return "Tea";
    }
}
