package dev.gaurav.patterns.structural.decorator;

import java.util.Objects;

/**
 * Abstract Decorator — the base for all condiment decorators.
 *
 * <p>Implements {@link Beverage} and wraps another {@link Beverage} instance.
 * Concrete decorators extend this class and override {@link #getDescription()} and
 * {@link #getCost()} to add their specific contribution, always delegating the rest
 * to the wrapped beverage via {@code super} calls or direct delegation.
 *
 * <p>The key insight: a {@code BeverageDecorator} <em>is-a</em> {@link Beverage}
 * (so it can substitute anywhere a {@link Beverage} is expected) and <em>has-a</em>
 * {@link Beverage} (so it can wrap any beverage, including other decorators).
 */
public abstract class BeverageDecorator implements Beverage {

    private final Beverage wrapped;

    /**
     * @param wrapped the beverage to decorate (must not be null)
     */
    protected BeverageDecorator(Beverage wrapped) {
        this.wrapped = Objects.requireNonNull(wrapped, "wrapped beverage must not be null");
    }

    /**
     * Returns the wrapped beverage's description. Concrete decorators should call
     * {@code super.getDescription()} and append their own contribution.
     */
    @Override
    public String getDescription() {
        return wrapped.getDescription();
    }

    /**
     * Returns the wrapped beverage's cost. Concrete decorators should call
     * {@code super.getCost()} and add their own price.
     */
    @Override
    public java.math.BigDecimal getCost() {
        return wrapped.getCost();
    }
}
