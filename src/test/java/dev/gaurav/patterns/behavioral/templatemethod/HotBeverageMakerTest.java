package dev.gaurav.patterns.behavioral.templatemethod;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Template Method pattern: {@link HotBeverageMaker} subclasses.
 */
@DisplayName("Template Method: Hot Beverage Maker")
class HotBeverageMakerTest {

    // -------------------------------------------------------------------------
    // Invariant steps — every beverage must boil water and pour
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Invariant steps (shared by all beverages)")
    class InvariantSteps {

        @Test
        @DisplayName("Tea preparation always starts with 'Boiling water'")
        void tea_alwaysBoilsWater() {
            List<String> steps = new TeaMaker(false).prepare();
            assertEquals("Boiling water", steps.get(0));
        }

        @Test
        @DisplayName("Coffee preparation always starts with 'Boiling water'")
        void coffee_alwaysBoilsWater() {
            List<String> steps = new CoffeeMaker(false).prepare();
            assertEquals("Boiling water", steps.get(0));
        }

        @Test
        @DisplayName("Tea preparation always pours after brewing")
        void tea_alwaysPours() {
            List<String> steps = new TeaMaker(false).prepare();
            assertTrue(steps.get(2).toLowerCase().contains("pouring"));
        }

        @Test
        @DisplayName("prepare() returns an unmodifiable list")
        void prepare_returnsUnmodifiableList() {
            List<String> steps = new CoffeeMaker(false).prepare();
            assertThrows(UnsupportedOperationException.class, () -> steps.add("extra"));
        }
    }

    // -------------------------------------------------------------------------
    // TeaMaker
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("TeaMaker")
    class TeaMakerTests {

        @Test
        @DisplayName("Brew step contains 'Steeping the tea bag'")
        void tea_brewStepIsSteeeping() {
            List<String> steps = new TeaMaker(false).prepare();
            assertTrue(steps.get(1).contains("Steeping the tea bag"));
        }

        @Test
        @DisplayName("Without lemon: prepare() returns 3 steps (no condiment)")
        void tea_withoutLemon_hasThreeSteps() {
            List<String> steps = new TeaMaker(false).prepare();
            assertEquals(3, steps.size());
        }

        @Test
        @DisplayName("With lemon: prepare() returns 4 steps including lemon step")
        void tea_withLemon_hasFourStepsIncludingLemon() {
            List<String> steps = new TeaMaker(true).prepare();
            assertAll(
                    () -> assertEquals(4, steps.size()),
                    () -> assertTrue(steps.get(3).toLowerCase().contains("lemon"))
            );
        }

        @Test
        @DisplayName("getBeverageName() returns 'Tea'")
        void tea_beverageName() {
            assertEquals("Tea", new TeaMaker(false).getBeverageName());
        }
    }

    // -------------------------------------------------------------------------
    // CoffeeMaker
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("CoffeeMaker")
    class CoffeeMakerTests {

        @Test
        @DisplayName("Brew step contains 'filter'")
        void coffee_brewStepInvolvesFilter() {
            List<String> steps = new CoffeeMaker(false).prepare();
            assertTrue(steps.get(1).toLowerCase().contains("filter"));
        }

        @Test
        @DisplayName("Without milk: prepare() returns 3 steps")
        void coffee_withoutMilk_hasThreeSteps() {
            assertEquals(3, new CoffeeMaker(false).prepare().size());
        }

        @Test
        @DisplayName("With milk and sugar: prepare() returns 4 steps")
        void coffee_withMilkAndSugar_hasFourSteps() {
            List<String> steps = new CoffeeMaker(true).prepare();
            assertAll(
                    () -> assertEquals(4, steps.size()),
                    () -> assertTrue(steps.get(3).toLowerCase().contains("milk"))
            );
        }
    }

    // -------------------------------------------------------------------------
    // HotChocolateMaker
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("HotChocolateMaker")
    class HotChocolateMakerTests {

        @Test
        @DisplayName("Always produces 4 steps (condiment is mandatory)")
        void hotChocolate_alwaysFourSteps() {
            assertEquals(4, new HotChocolateMaker().prepare().size());
        }

        @Test
        @DisplayName("Condiment step contains 'whipped cream'")
        void hotChocolate_condimentIsWhippedCream() {
            List<String> steps = new HotChocolateMaker().prepare();
            assertTrue(steps.get(3).toLowerCase().contains("whipped cream"));
        }

        @Test
        @DisplayName("getBeverageName() returns 'Hot Chocolate'")
        void hotChocolate_beverageName() {
            assertEquals("Hot Chocolate", new HotChocolateMaker().getBeverageName());
        }
    }

    // -------------------------------------------------------------------------
    // Template method immutability — algorithm structure cannot be changed
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("All beverages share the same first step: boiling water")
    void allBeverages_shareFirstStep() {
        String teaFirst  = new TeaMaker(false).prepare().get(0);
        String coffeeFirst = new CoffeeMaker(false).prepare().get(0);
        String chocoFirst  = new HotChocolateMaker().prepare().get(0);

        assertAll(
                () -> assertEquals(teaFirst, coffeeFirst),
                () -> assertEquals(coffeeFirst, chocoFirst)
        );
    }
}
