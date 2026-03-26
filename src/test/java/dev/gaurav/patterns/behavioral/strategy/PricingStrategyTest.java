package dev.gaurav.patterns.behavioral.strategy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit and integration tests for the Strategy pattern: pricing strategies and {@link ShoppingCart}.
 */
@DisplayName("Strategy: Shopping cart pricing strategies")
class PricingStrategyTest {

    private CartItem item10x2;   // $10 × 2 = $20
    private CartItem item25x1;   // $25 × 1 = $25

    @BeforeEach
    void setUp() {
        item10x2 = new CartItem("Widget", new BigDecimal("10.00"), 2);
        item25x1 = new CartItem("Gadget", new BigDecimal("25.00"), 1);
    }

    // -------------------------------------------------------------------------
    // RegularPricingStrategy
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("RegularPricingStrategy")
    class RegularPricing {

        @Test
        @DisplayName("Returns sum of all item subtotals")
        void regular_sumsSutotals() {
            ShoppingCart cart = new ShoppingCart(new RegularPricingStrategy());
            cart.addItem(item10x2);
            cart.addItem(item25x1);
            assertEquals(new BigDecimal("45.00"), cart.total());
        }

        @Test
        @DisplayName("Empty cart returns $0.00")
        void regular_emptyCart_returnsZero() {
            ShoppingCart cart = new ShoppingCart(new RegularPricingStrategy());
            assertEquals(BigDecimal.ZERO, cart.total());
        }
    }

    // -------------------------------------------------------------------------
    // PercentageDiscountStrategy
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("PercentageDiscountStrategy")
    class PercentageDiscount {

        @Test
        @DisplayName("20% off $45 cart results in $36.00")
        void percentage_twentyPercent_off() {
            ShoppingCart cart = new ShoppingCart(new PercentageDiscountStrategy(new BigDecimal("20")));
            cart.addItem(item10x2);
            cart.addItem(item25x1);
            assertEquals(new BigDecimal("36.00"), cart.total());
        }

        @Test
        @DisplayName("0% discount returns full price")
        void percentage_zeroPercent_returnsFullPrice() {
            ShoppingCart cart = new ShoppingCart(new PercentageDiscountStrategy(BigDecimal.ZERO));
            cart.addItem(item25x1);
            assertEquals(new BigDecimal("25.00"), cart.total());
        }

        @Test
        @DisplayName("100% discount returns $0.00")
        void percentage_hundredPercent_returnsZero() {
            ShoppingCart cart = new ShoppingCart(new PercentageDiscountStrategy(new BigDecimal("100")));
            cart.addItem(item25x1);
            assertEquals(new BigDecimal("0.00"), cart.total());
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for negative percent")
        void percentage_throwsForNegativePercent() {
            assertThrows(IllegalArgumentException.class,
                    () -> new PercentageDiscountStrategy(new BigDecimal("-1")));
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for percent > 100")
        void percentage_throwsForOver100Percent() {
            assertThrows(IllegalArgumentException.class,
                    () -> new PercentageDiscountStrategy(new BigDecimal("101")));
        }
    }

    // -------------------------------------------------------------------------
    // FixedDiscountStrategy
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("FixedDiscountStrategy")
    class FixedDiscount {

        @Test
        @DisplayName("$5 off $45 cart returns $40.00")
        void fixed_fiveDollarsOff() {
            ShoppingCart cart = new ShoppingCart(new FixedDiscountStrategy(new BigDecimal("5.00")));
            cart.addItem(item10x2);
            cart.addItem(item25x1);
            assertEquals(new BigDecimal("40.00"), cart.total());
        }

        @Test
        @DisplayName("Discount larger than cart total is floored at $0.00")
        void fixed_discountLargerThanTotal_floorsAtZero() {
            ShoppingCart cart = new ShoppingCart(new FixedDiscountStrategy(new BigDecimal("100.00")));
            cart.addItem(item25x1);
            assertEquals(new BigDecimal("0.00"), cart.total());
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for zero discount")
        void fixed_throwsForZeroDiscount() {
            assertThrows(IllegalArgumentException.class,
                    () -> new FixedDiscountStrategy(BigDecimal.ZERO));
        }
    }

    // -------------------------------------------------------------------------
    // BuyOneGetOneFreeStrategy
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("BuyOneGetOneFreeStrategy")
    class BuyOneGetOneFree {

        @Test
        @DisplayName("4 units at $10 → pay for 2 → $20.00")
        void bogo_fourUnits_paysForTwo() {
            ShoppingCart cart = new ShoppingCart(new BuyOneGetOneFreeStrategy());
            cart.addItem(new CartItem("T-Shirt", new BigDecimal("10.00"), 4));
            assertEquals(new BigDecimal("20.00"), cart.total());
        }

        @Test
        @DisplayName("3 units at $10 → pay for 2 → $20.00 (odd quantity rounds up)")
        void bogo_threeUnits_paysForTwo() {
            ShoppingCart cart = new ShoppingCart(new BuyOneGetOneFreeStrategy());
            cart.addItem(new CartItem("T-Shirt", new BigDecimal("10.00"), 3));
            assertEquals(new BigDecimal("20.00"), cart.total());
        }

        @Test
        @DisplayName("1 unit at $25 → pays full price")
        void bogo_oneUnit_paysFullPrice() {
            ShoppingCart cart = new ShoppingCart(new BuyOneGetOneFreeStrategy());
            cart.addItem(item25x1);
            assertEquals(new BigDecimal("25.00"), cart.total());
        }
    }

    // -------------------------------------------------------------------------
    // ShoppingCart — runtime strategy swap
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("ShoppingCart — runtime strategy swap")
    class CartStrategySwap {

        @Test
        @DisplayName("Total changes when strategy is swapped at runtime")
        void strategySwap_changesTotal() {
            ShoppingCart cart = new ShoppingCart(new RegularPricingStrategy());
            cart.addItem(item10x2);
            cart.addItem(item25x1);

            BigDecimal regularTotal = cart.total();
            assertEquals(new BigDecimal("45.00"), regularTotal);

            cart.setPricingStrategy(new PercentageDiscountStrategy(new BigDecimal("10")));
            BigDecimal discountedTotal = cart.total();

            assertAll(
                    () -> assertEquals(new BigDecimal("40.50"), discountedTotal),
                    () -> assertTrue(discountedTotal.compareTo(regularTotal) < 0)
            );
        }

        @Test
        @DisplayName("activePricingStrategy() describes current strategy")
        void activePricingStrategy_returnsDescription() {
            ShoppingCart cart = new ShoppingCart(new RegularPricingStrategy());
            assertTrue(cart.activePricingStrategy().contains("no discount"));

            cart.setPricingStrategy(new BuyOneGetOneFreeStrategy());
            assertTrue(cart.activePricingStrategy().contains("Buy One Get One Free"));
        }

        @Test
        @DisplayName("setPricingStrategy() throws NullPointerException for null")
        void setPricingStrategy_throwsForNull() {
            ShoppingCart cart = new ShoppingCart(new RegularPricingStrategy());
            assertThrows(NullPointerException.class, () -> cart.setPricingStrategy(null));
        }
    }
}
