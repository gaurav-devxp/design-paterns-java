package dev.gaurav.patterns.behavioral.templatemethod;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Abstract Class (Template) in the Template Method pattern.
 *
 * <p><b>Pattern:</b> Template Method
 *
 * <p><b>Intent:</b> Define the skeleton of an algorithm in an operation, deferring some steps
 * to subclasses. Template Method lets subclasses redefine certain steps of an algorithm
 * without changing the algorithm's overall structure.
 *
 * <p><b>Problem it solves:</b> Preparing a hot beverage always follows the same outline:
 * boil water → brew the main ingredient → pour into cup → optionally add condiments.
 * Without Template Method each beverage class would duplicate the boiling and pouring steps.
 * The abstract class defines the <em>invariant</em> steps (boil, pour) and declares the
 * <em>variant</em> steps ({@link #brew()}, {@link #addCondiments()}) for subclasses to implement.
 *
 * <p><b>Hooks:</b> {@link #addCondiments()} is a <em>hook</em> — an optional step with a default
 * implementation (return empty). Subclasses can override it to add behaviour without being forced to.
 *
 * <p><b>Key distinction from Strategy:</b>
 * <ul>
 *   <li><b>Template Method</b> uses inheritance — the algorithm is fixed; parts are filled by subclasses</li>
 *   <li><b>Strategy</b> uses composition — the entire algorithm is swappable at runtime</li>
 * </ul>
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>You want to implement the invariant parts of an algorithm once and leave it to
 *       subclasses to implement the behavior that can vary</li>
 *   <li>You want to control subclass extensions (only override the designated hook points)</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Inheritance is a strong coupling — changes to the template affect all subclasses</li>
 *   <li>The Hollywood Principle ("Don't call us, we'll call you") can be confusing to newcomers</li>
 * </ul>
 *
 * <p>Concrete subclasses: {@link TeaMaker}, {@link CoffeeMaker}, {@link HotChocolateMaker}.
 */
public abstract class HotBeverageMaker {

    /**
     * The Template Method — defines the fixed algorithm for preparing a hot beverage.
     *
     * <p>Steps executed in order:
     * <ol>
     *   <li>Boil water</li>
     *   <li>Brew (abstract — subclass defines this)</li>
     *   <li>Pour into cup</li>
     *   <li>Add condiments (optional hook)</li>
     * </ol>
     *
     * @return an ordered list of steps performed (useful for testing and logging)
     */
    public final List<String> prepare() {
        List<String> steps = new ArrayList<>();
        steps.add(boilWater());
        steps.add(brew());
        steps.add(pourInCup());
        addCondiments().ifPresent(steps::add);
        System.out.printf("[%s] Ready: %s%n", getBeverageName(), steps);
        return Collections.unmodifiableList(steps);
    }

    // ---- Invariant steps ----

    private String boilWater() {
        return "Boiling water";
    }

    private String pourInCup() {
        return "Pouring %s into cup".formatted(getBeverageName().toLowerCase());
    }

    // ---- Abstract steps (must be implemented by subclasses) ----

    /**
     * Brews the main ingredient of the beverage (e.g., steeping tea, filtering coffee).
     *
     * @return a description of the brewing step
     */
    protected abstract String brew();

    // ---- Hook (optional override) ----

    /**
     * Optionally adds condiments (e.g., sugar, milk, marshmallows).
     * Default implementation returns {@link Optional#empty()} — no condiments.
     *
     * @return the condiment step description, or empty if none
     */
    protected Optional<String> addCondiments() {
        return Optional.empty();
    }

    /**
     * Returns the name of the beverage produced by this maker (used in logging).
     *
     * @return beverage name
     */
    public abstract String getBeverageName();
}
