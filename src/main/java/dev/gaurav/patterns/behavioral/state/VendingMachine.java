package dev.gaurav.patterns.behavioral.state;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Context in the State pattern — the vending machine.
 *
 * <p>Delegates every operation to its current {@link VendingMachineState}.
 * State objects call {@link #setState(VendingMachineState)} to drive transitions.
 *
 * <p><b>State transition diagram:</b>
 * <pre>
 *   ┌──────────────────────────────────────────────────────────┐
 *   │                      [OutOfStock]                        │
 *   │                          ↑ inventory=0                   │
 *   │  [Idle] ──insertCoin──► [HasMoney] ──selectProduct──►    │
 *   │     ↑                      │  ↑                          │
 *   │     │    ◄──── cancel ─────┘  │                          │
 *   │     │                    [Dispensing] ──dispense──► [Idle]│
 *   └──────────────────────────────────────────────────────────┘
 * </pre>
 */
public final class VendingMachine {

    private VendingMachineState currentState;
    private BigDecimal balance = BigDecimal.ZERO;
    private String selectedProduct = null;
    private final Map<String, Integer> inventory = new HashMap<>();
    private final Map<String, BigDecimal> prices = new HashMap<>();

    // Shared singleton state instances — stateless, so safe to reuse
    private final IdleState idleState = new IdleState();
    private final HasMoneyState hasMoneyState = new HasMoneyState();
    private final DispensingState dispensingState = new DispensingState();
    private final OutOfStockState outOfStockState = new OutOfStockState();

    public VendingMachine() {
        this.currentState = idleState;
    }

    /**
     * Stocks a product with a given quantity and unit price.
     *
     * @param product  the product name
     * @param quantity the number of units to add (must be positive)
     * @param price    the unit price (must be positive)
     */
    public void stock(String product, int quantity, BigDecimal price) {
        Objects.requireNonNull(product, "product must not be null");
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be positive");
        Objects.requireNonNull(price, "price must not be null");
        if (price.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("price must be positive");

        inventory.merge(product, quantity, Integer::sum);
        prices.put(product, price);
    }

    // ---- Delegated to current state ----

    public void insertCoin(BigDecimal amount) { currentState.insertCoin(this, amount); }
    public void selectProduct(String product) { currentState.selectProduct(this, product); }
    public void dispense()                    { currentState.dispense(this); }
    public void cancel()                      { currentState.cancel(this); }

    // ---- State transitions (called by states) ----

    void setState(VendingMachineState state) {
        System.out.printf("[VendingMachine] %s → %s%n", currentState.stateName(), state.stateName());
        this.currentState = Objects.requireNonNull(state);
    }

    void addBalance(BigDecimal amount) { this.balance = balance.add(amount); }
    void clearBalance()                { this.balance = BigDecimal.ZERO; }
    void setSelectedProduct(String p)  { this.selectedProduct = p; }
    void clearSelectedProduct()        { this.selectedProduct = null; }

    void decrementInventory(String product) {
        inventory.computeIfPresent(product, (k, v) -> v - 1);
        // Check if machine is now empty
        boolean anyLeft = inventory.values().stream().anyMatch(q -> q > 0);
        if (!anyLeft) {
            setState(outOfStockState);
        }
    }

    // ---- Pre-built state accessors (used by state classes for transitions) ----

    IdleState       getIdleState()        { return idleState; }
    HasMoneyState   getHasMoneyState()    { return hasMoneyState; }
    DispensingState getDispensingState()  { return dispensingState; }
    OutOfStockState getOutOfStockState()  { return outOfStockState; }

    // ---- Inspection ----

    public BigDecimal getBalance()           { return balance; }
    public Optional<String> getSelectedProduct() { return Optional.ofNullable(selectedProduct); }
    public int getInventory(String product)  { return inventory.getOrDefault(product, 0); }
    public Optional<BigDecimal> getPrice(String product) { return Optional.ofNullable(prices.get(product)); }
    public String getCurrentStateName()      { return currentState.stateName(); }
    public VendingMachineState getCurrentState() { return currentState; }
}
