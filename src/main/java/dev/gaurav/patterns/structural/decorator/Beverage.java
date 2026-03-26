package dev.gaurav.patterns.structural.decorator;

import java.math.BigDecimal;

/**
 * Component interface in the Decorator pattern.
 *
 * <p><b>Pattern:</b> Decorator
 *
 * <p><b>Intent:</b> Attach additional responsibilities to an object dynamically.
 * Decorators provide a flexible alternative to subclassing for extending functionality.
 *
 * <p><b>Problem it solves:</b> A coffee shop has base beverages (espresso, house blend, etc.)
 * and many optional condiments (milk, sugar, vanilla, whipped cream, etc.). Modelling every
 * combination as a subclass leads to a class explosion — N beverages × M condiments quickly
 * becomes unmanageable. The Decorator pattern wraps a {@code Beverage} in zero or more
 * {@link BeverageDecorator} instances at runtime, composing exactly the drink the customer orders.
 *
 * <p><b>Key distinction from Composite:</b> Both use a common interface and wrap objects.
 * Composite represents tree structures (part-whole); Decorator adds behaviour to a single object.
 * Decorators are aware that they wrap exactly one component; Composites may wrap many.
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>Add responsibilities to individual objects dynamically and transparently, without
 *       affecting other objects</li>
 *   <li>Withdraw responsibilities as easily as they are added</li>
 *   <li>Extension by subclassing is impractical (too many independent extensions possible)</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Many small objects — deeply-stacked decorators can be hard to debug</li>
 *   <li>A decorator and its component are not identical ({@code instanceof} checks break
 *       if client code relies on the component's concrete type)</li>
 * </ul>
 *
 * <p>Concrete components: {@link Espresso}, {@link HouseBlend}, {@link DarkRoast}.
 * Decorators: {@link Milk}, {@link Sugar}, {@link WhippedCream}, {@link Vanilla}.
 */
public interface Beverage {

    /**
     * Returns a description of this beverage including any added condiments.
     *
     * @return description string (e.g., "Espresso, Milk, Sugar")
     */
    String getDescription();

    /**
     * Returns the total cost of this beverage including all decorators.
     *
     * @return price in currency units (always ≥ 0)
     */
    BigDecimal getCost();
}
