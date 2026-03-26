package dev.gaurav.patterns.behavioral.state;

import java.math.BigDecimal;

/**
 * Concrete State — a product has been selected and is being dispensed.
 */
public final class DispensingState implements VendingMachineState {

    @Override
    public void insertCoin(VendingMachine machine, BigDecimal amount) {
        System.out.println("[DispensingState] Please wait — currently dispensing");
    }

    @Override
    public void selectProduct(VendingMachine machine, String product) {
        System.out.println("[DispensingState] Please wait — currently dispensing");
    }

    @Override
    public void dispense(VendingMachine machine) {
        String product = machine.getSelectedProduct()
                .orElseThrow(() -> new IllegalStateException("No product selected for dispensing"));
        BigDecimal price = machine.getPrice(product).orElseThrow();
        BigDecimal change = machine.getBalance().subtract(price);

        System.out.printf("[DispensingState] Dispensing '%s'%n", product);

        machine.decrementInventory(product);
        machine.clearSelectedProduct();

        if (change.compareTo(BigDecimal.ZERO) > 0) {
            System.out.printf("[DispensingState] Returning change: $%.2f%n", change);
        }
        machine.clearBalance();

        // Only transition to Idle if machine didn't become out-of-stock during decrementInventory
        if (machine.getCurrentStateName().equals(stateName())) {
            machine.setState(machine.getIdleState());
        }
    }

    @Override
    public void cancel(VendingMachine machine) {
        System.out.println("[DispensingState] Cannot cancel — dispensing in progress");
    }

    @Override
    public String stateName() { return "Dispensing"; }
}
