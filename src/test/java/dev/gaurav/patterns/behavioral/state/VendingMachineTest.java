package dev.gaurav.patterns.behavioral.state;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit and integration tests for the State pattern: {@link VendingMachine}.
 */
@DisplayName("State: VendingMachine")
class VendingMachineTest {

    private VendingMachine machine;

    @BeforeEach
    void setUp() {
        machine = new VendingMachine();
        machine.stock("Cola", 3, new BigDecimal("1.50"));
        machine.stock("Water", 2, new BigDecimal("1.00"));
    }

    // -------------------------------------------------------------------------
    // Initial state
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("Machine starts in Idle state with zero balance")
    void initialState_isIdleWithZeroBalance() {
        assertAll(
                () -> assertEquals("Idle", machine.getCurrentStateName()),
                () -> assertEquals(BigDecimal.ZERO, machine.getBalance())
        );
    }

    // -------------------------------------------------------------------------
    // Idle state transitions
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("From Idle state")
    class FromIdleState {

        @Test
        @DisplayName("insertCoin() transitions to HasMoney state")
        void insertCoin_transitionsToHasMoney() {
            machine.insertCoin(new BigDecimal("2.00"));
            assertEquals("HasMoney", machine.getCurrentStateName());
        }

        @Test
        @DisplayName("selectProduct() in Idle state does not change state")
        void selectProduct_inIdle_remainsIdle() {
            machine.selectProduct("Cola");
            assertEquals("Idle", machine.getCurrentStateName());
        }

        @Test
        @DisplayName("cancel() in Idle state does not change state")
        void cancel_inIdle_remainsIdle() {
            machine.cancel();
            assertEquals("Idle", machine.getCurrentStateName());
        }
    }

    // -------------------------------------------------------------------------
    // HasMoney state transitions
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("From HasMoney state")
    class FromHasMoneyState {

        @BeforeEach
        void insertMoney() {
            machine.insertCoin(new BigDecimal("2.00"));
        }

        @Test
        @DisplayName("cancel() refunds balance and returns to Idle")
        void cancel_refundsAndReturnsToIdle() {
            machine.cancel();

            assertAll(
                    () -> assertEquals("Idle", machine.getCurrentStateName()),
                    () -> assertEquals(BigDecimal.ZERO, machine.getBalance())
            );
        }

        @Test
        @DisplayName("insertCoin() accumulates balance and stays in HasMoney")
        void additionalCoin_accumulatesBalance() {
            machine.insertCoin(new BigDecimal("0.50"));

            assertAll(
                    () -> assertEquals("HasMoney", machine.getCurrentStateName()),
                    () -> assertEquals(new BigDecimal("2.50"), machine.getBalance())
            );
        }

        @Test
        @DisplayName("selectProduct() with sufficient funds triggers dispense and returns to Idle")
        void selectProduct_withSufficientFunds_returnsToIdle() {
            machine.selectProduct("Cola");   // $1.50, balance $2.00

            assertAll(
                    () -> assertEquals("Idle", machine.getCurrentStateName()),
                    () -> assertEquals(BigDecimal.ZERO, machine.getBalance()),
                    () -> assertEquals(2, machine.getInventory("Cola"))
            );
        }

        @Test
        @DisplayName("selectProduct() with insufficient funds stays in HasMoney")
        void selectProduct_insufficientFunds_staysInHasMoney() {
            machine.cancel();              // refund the $2.00
            machine.insertCoin(new BigDecimal("0.50"));  // only $0.50
            machine.selectProduct("Cola"); // needs $1.50

            assertEquals("HasMoney", machine.getCurrentStateName());
        }

        @Test
        @DisplayName("selectProduct() for out-of-stock item stays in HasMoney")
        void selectProduct_outOfStockItem_staysInHasMoney() {
            // Drain Cola inventory
            machine.selectProduct("Cola"); // 1st purchase
            machine.insertCoin(new BigDecimal("2.00"));
            machine.selectProduct("Cola"); // 2nd
            machine.insertCoin(new BigDecimal("2.00"));
            machine.selectProduct("Cola"); // 3rd — now Cola is 0
            machine.insertCoin(new BigDecimal("2.00"));
            machine.selectProduct("Cola"); // should fail — out of stock

            assertEquals("HasMoney", machine.getCurrentStateName());
        }
    }

    // -------------------------------------------------------------------------
    // OutOfStock state
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("OutOfStock state")
    class OutOfStockState {

        @BeforeEach
        void drainInventory() {
            // Drain all Cola (3) and Water (2)
            for (int i = 0; i < 3; i++) {
                machine.insertCoin(new BigDecimal("2.00"));
                machine.selectProduct("Cola");
            }
            for (int i = 0; i < 2; i++) {
                machine.insertCoin(new BigDecimal("2.00"));
                machine.selectProduct("Water");
            }
        }

        @Test
        @DisplayName("Machine transitions to OutOfStock after last item is dispensed")
        void machine_transitionsToOutOfStockWhenEmpty() {
            assertEquals("OutOfStock", machine.getCurrentStateName());
        }

        @Test
        @DisplayName("selectProduct() in OutOfStock state is rejected")
        void selectProduct_rejected_inOutOfStock() {
            machine.selectProduct("Cola");
            assertEquals("OutOfStock", machine.getCurrentStateName());
        }

        @Test
        @DisplayName("insertCoin() in OutOfStock immediately returns money (balance stays zero)")
        void insertCoin_returnsMoneyImmediately_inOutOfStock() {
            machine.insertCoin(new BigDecimal("2.00"));
            assertEquals(BigDecimal.ZERO, machine.getBalance());
            assertEquals("OutOfStock", machine.getCurrentStateName());
        }
    }

    // -------------------------------------------------------------------------
    // Full purchase flow integration
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("Full purchase: insert → select → idle; inventory decremented")
    void fullPurchase_decrementInventoryAndReturnToIdle() {
        machine.insertCoin(new BigDecimal("1.50"));
        machine.selectProduct("Cola");

        assertAll(
                () -> assertEquals("Idle", machine.getCurrentStateName()),
                () -> assertEquals(2, machine.getInventory("Cola"))
        );
    }
}
