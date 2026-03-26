package dev.gaurav.patterns.behavioral.state;

import java.math.BigDecimal;

/**
 * Concrete State — money has been inserted; the machine is awaiting a product selection.
 */
public final class HasMoneyState implements VendingMachineState {

    @Override
    public void insertCoin(VendingMachine machine, BigDecimal amount) {
        machine.addBalance(amount);
        System.out.printf("[HasMoneyState] Additional coin: $%.2f. Total balance: $%.2f%n",
                amount, machine.getBalance());
    }

    @Override
    public void selectProduct(VendingMachine machine, String product) {
        if (machine.getInventory(product) == 0) {
            System.out.printf("[HasMoneyState] '%s' is out of stock%n", product);
            return;
        }
        BigDecimal price = machine.getPrice(product)
                .orElseThrow(() -> new IllegalArgumentException("Unknown product: " + product));

        if (machine.getBalance().compareTo(price) < 0) {
            System.out.printf("[HasMoneyState] Insufficient funds. Need $%.2f, have $%.2f%n",
                    price, machine.getBalance());
            return;
        }
        machine.setSelectedProduct(product);
        System.out.printf("[HasMoneyState] Selected '%s' ($%.2f). Dispensing...%n", product, price);
        machine.setState(machine.getDispensingState());
        machine.dispense();   // immediately trigger dispensing
    }

    @Override
    public void dispense(VendingMachine machine) {
        System.out.println("[HasMoneyState] Please select a product first");
    }

    @Override
    public void cancel(VendingMachine machine) {
        System.out.printf("[HasMoneyState] Refunding $%.2f%n", machine.getBalance());
        machine.clearBalance();
        machine.setState(machine.getIdleState());
    }

    @Override
    public String stateName() { return "HasMoney"; }
}
