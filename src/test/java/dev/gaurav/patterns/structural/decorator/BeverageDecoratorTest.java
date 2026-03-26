package dev.gaurav.patterns.structural.decorator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit and integration tests for the Decorator pattern: beverages and condiment decorators.
 */
@DisplayName("Decorator: Beverage condiments")
class BeverageDecoratorTest {

    // -------------------------------------------------------------------------
    // Concrete components (no decorators)
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Concrete components — undecorated")
    class ConcreteComponents {

        @Test
        @DisplayName("Espresso has correct base description and cost")
        void espresso_hasCorrectBaseState() {
            Beverage b = new Espresso();
            assertAll(
                    () -> assertEquals("Espresso", b.getDescription()),
                    () -> assertEquals(new BigDecimal("1.99"), b.getCost())
            );
        }

        @Test
        @DisplayName("HouseBlend has correct base description and cost")
        void houseBlend_hasCorrectBaseState() {
            Beverage b = new HouseBlend();
            assertAll(
                    () -> assertEquals("House Blend Coffee", b.getDescription()),
                    () -> assertEquals(new BigDecimal("0.89"), b.getCost())
            );
        }

        @Test
        @DisplayName("DarkRoast has correct base description and cost")
        void darkRoast_hasCorrectBaseState() {
            Beverage b = new DarkRoast();
            assertAll(
                    () -> assertEquals("Dark Roast Coffee", b.getDescription()),
                    () -> assertEquals(new BigDecimal("0.99"), b.getCost())
            );
        }
    }

    // -------------------------------------------------------------------------
    // Single decorators
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Single condiment decorators")
    class SingleDecorators {

        @Test
        @DisplayName("Milk appends ', Milk' to description and adds $0.25")
        void milk_addsDescriptionAndCost() {
            Beverage b = new Milk(new Espresso());
            assertAll(
                    () -> assertEquals("Espresso, Milk", b.getDescription()),
                    () -> assertEquals(new BigDecimal("2.24"), b.getCost())
            );
        }

        @Test
        @DisplayName("Sugar appends ', Sugar' to description and adds $0.10")
        void sugar_addsDescriptionAndCost() {
            Beverage b = new Sugar(new HouseBlend());
            assertAll(
                    () -> assertEquals("House Blend Coffee, Sugar", b.getDescription()),
                    () -> assertEquals(new BigDecimal("0.99"), b.getCost())
            );
        }

        @Test
        @DisplayName("WhippedCream appends ', Whipped Cream' and adds $0.50")
        void whippedCream_addsDescriptionAndCost() {
            Beverage b = new WhippedCream(new DarkRoast());
            assertAll(
                    () -> assertEquals("Dark Roast Coffee, Whipped Cream", b.getDescription()),
                    () -> assertEquals(new BigDecimal("1.49"), b.getCost())
            );
        }

        @Test
        @DisplayName("Vanilla appends ', Vanilla' and adds $0.35")
        void vanilla_addsDescriptionAndCost() {
            Beverage b = new Vanilla(new Espresso());
            assertAll(
                    () -> assertEquals("Espresso, Vanilla", b.getDescription()),
                    () -> assertEquals(new BigDecimal("2.34"), b.getCost())
            );
        }
    }

    // -------------------------------------------------------------------------
    // Stacked decorators (integration)
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Stacked decorators")
    class StackedDecorators {

        @Test
        @DisplayName("Espresso + Milk + Sugar accumulates descriptions and costs correctly")
        void espresso_milk_sugar_stacksCorrectly() {
            Beverage b = new Sugar(new Milk(new Espresso()));
            // 1.99 + 0.25 + 0.10 = 2.34
            assertAll(
                    () -> assertEquals("Espresso, Milk, Sugar", b.getDescription()),
                    () -> assertEquals(new BigDecimal("2.34"), b.getCost())
            );
        }

        @Test
        @DisplayName("DarkRoast + double Milk (same condiment twice) accumulates correctly")
        void doubleMilk_addsCondimentTwice() {
            Beverage b = new Milk(new Milk(new DarkRoast()));
            // 0.99 + 0.25 + 0.25 = 1.49
            assertAll(
                    () -> assertEquals("Dark Roast Coffee, Milk, Milk", b.getDescription()),
                    () -> assertEquals(new BigDecimal("1.49"), b.getCost())
            );
        }

        @Test
        @DisplayName("Full order: HouseBlend + Milk + Vanilla + WhippedCream")
        void fullOrder_houseBlend_milk_vanilla_whippedCream() {
            Beverage b = new WhippedCream(new Vanilla(new Milk(new HouseBlend())));
            // 0.89 + 0.25 + 0.35 + 0.50 = 1.99
            assertAll(
                    () -> assertEquals("House Blend Coffee, Milk, Vanilla, Whipped Cream",
                            b.getDescription()),
                    () -> assertEquals(new BigDecimal("1.99"), b.getCost())
            );
        }

        @Test
        @DisplayName("Decorators can wrap any Beverage, including other decorators (polymorphism)")
        void decorator_implementsBeverageInterface() {
            Beverage base = new Espresso();
            Beverage decorated = new Milk(base);

            // Both are assignable to Beverage — decorator is transparent to the client
            assertInstanceOf(Beverage.class, decorated);
        }
    }

    // -------------------------------------------------------------------------
    // Guard clauses
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("BeverageDecorator throws NullPointerException when wrapping null")
    void decorator_throwsForNullBeverage() {
        assertThrows(NullPointerException.class, () -> new Milk(null));
        assertThrows(NullPointerException.class, () -> new Sugar(null));
        assertThrows(NullPointerException.class, () -> new WhippedCream(null));
        assertThrows(NullPointerException.class, () -> new Vanilla(null));
    }
}
