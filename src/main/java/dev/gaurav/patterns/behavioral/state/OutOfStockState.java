package dev.gaurav.patterns.behavioral.state;

import java.math.BigDecimal;

/**
 * Concrete State — the machine has no products left to dispense.
 *
 * <p>All operations except coin insertion (with refund) and restocking are rejected.
 */
public final class OutOfStockState implements VendingMachineState {

    @Override
    public void insertCoin(VendingMachine machine, BigDecimal amount) {
        System.out.printf("[OutOfStockState] Machine is empty. Returning $%.2f%n", amount);
        // Money is not added to balance — immediately returned
    }

    @Override
    public void selectProduct(VendingMachine machine, String product) {
        System.out.println("[OutOfStockState] Machine is out of stock");
    }

    @Override
    public void dispense(VendingMachine machine) {
        System.out.println("[OutOfStockState] Machine is out of stock — nothing to dispense");
    }

    @Override
    public void cancel(VendingMachine machine) {
        System.out.println("[OutOfStockState] Machine is out of stock");
    }

    @Override
    public String stateName() { return "OutOfStock"; }
}
