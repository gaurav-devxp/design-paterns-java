package dev.gaurav.patterns.behavioral.state;

import java.math.BigDecimal;

/**
 * State interface in the State pattern.
 *
 * <p><b>Pattern:</b> State
 *
 * <p><b>Intent:</b> Allow an object to alter its behavior when its internal state changes.
 * The object will appear to change its class.
 *
 * <p><b>Problem it solves:</b> A vending machine behaves differently depending on whether it
 * has money inserted, is out of stock, or is currently dispensing. Without State, the machine
 * would be a tangle of nested {@code if/else} or {@code switch} statements — each operation
 * checks the current state before deciding what to do. Adding a new state (e.g., "maintenance
 * mode") requires editing every method. The State pattern moves each state's behaviour into
 * its own class, and the machine simply delegates to its current state object.
 *
 * <p><b>Key distinction from Strategy:</b>
 * <ul>
 *   <li><b>State</b> — states are aware of each other and drive transitions themselves</li>
 *   <li><b>Strategy</b> — strategies are interchangeable algorithms; the context chooses which
 *       to use, and strategies typically do not know about each other</li>
 * </ul>
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>An object's behavior depends on its state and must change at runtime</li>
 *   <li>Operations have large multi-part conditionals that depend on the object's state</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Can proliferate state classes for machines with many states</li>
 *   <li>State transitions may be scattered across state classes — harder to see the full
 *       transition table in one place (use a diagram or a comment in the context class)</li>
 * </ul>
 *
 * <p>Concrete states: {@link IdleState}, {@link HasMoneyState},
 * {@link DispensingState}, {@link OutOfStockState}.
 */
public interface VendingMachineState {

    /**
     * Called when the user inserts coins.
     *
     * @param machine the context
     * @param amount  the amount of money inserted
     */
    void insertCoin(VendingMachine machine, BigDecimal amount);

    /**
     * Called when the user selects a product.
     *
     * @param machine the context
     * @param product the product name to dispense
     */
    void selectProduct(VendingMachine machine, String product);

    /**
     * Called to dispense the selected product.
     *
     * @param machine the context
     */
    void dispense(VendingMachine machine);

    /**
     * Called when the user requests a refund.
     *
     * @param machine the context
     */
    void cancel(VendingMachine machine);

    /**
     * A short human-readable name for this state (used in logs and tests).
     *
     * @return state name
     */
    String stateName();
}
