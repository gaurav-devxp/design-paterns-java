package dev.gaurav.patterns.behavioral.state;

import java.math.BigDecimal;

/**
 * Concrete State — the machine is waiting for the user to insert money.
 */
public final class IdleState implements VendingMachineState {

    @Override
    public void insertCoin(VendingMachine machine, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("[IdleState] Invalid coin amount — ignoring");
            return;
        }
        machine.addBalance(amount);
        System.out.printf("[IdleState] Coin inserted: $%.2f. Balance: $%.2f%n",
                amount, machine.getBalance());
        machine.setState(machine.getHasMoneyState());
    }

    @Override
    public void selectProduct(VendingMachine machine, String product) {
        System.out.println("[IdleState] Please insert money first");
    }

    @Override
    public void dispense(VendingMachine machine) {
        System.out.println("[IdleState] Please insert money and select a product first");
    }

    @Override
    public void cancel(VendingMachine machine) {
        System.out.println("[IdleState] Nothing to cancel — no money inserted");
    }

    @Override
    public String stateName() { return "Idle"; }
}
