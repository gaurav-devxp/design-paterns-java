package dev.gaurav.patterns.structural.flyweight;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit and integration tests for the Flyweight pattern: {@link TreeTypeFactory}, {@link Tree}, {@link Forest}.
 */
@DisplayName("Flyweight: Forest tree rendering")
class FlyweightForestTest {

    private TreeTypeFactory factory;

    @BeforeEach
    void setUp() {
        factory = new TreeTypeFactory();
    }

    // -------------------------------------------------------------------------
    // TreeTypeFactory — sharing behaviour
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("TreeTypeFactory — flyweight sharing")
    class FactoryTests {

        @Test
        @DisplayName("First request creates a new TreeType")
        void getTreeType_createsNewInstanceOnFirstRequest() {
            TreeType type = factory.getTreeType("Oak", "dark green", "oak_texture.png");
            assertNotNull(type);
            assertEquals(1, factory.poolSize());
        }

        @Test
        @DisplayName("Second request for the same parameters returns the SAME instance")
        void getTreeType_returnsSameInstanceForIdenticalParameters() {
            TreeType first = factory.getTreeType("Pine", "green", "pine_texture.png");
            TreeType second = factory.getTreeType("Pine", "green", "pine_texture.png");

            assertSame(first, second, "Identical parameters must return the identical flyweight");
            assertEquals(1, factory.poolSize(), "Pool must not grow for a repeated request");
        }

        @Test
        @DisplayName("Different parameters produce different instances in the pool")
        void getTreeType_differentParametersProduceDifferentInstances() {
            TreeType oak = factory.getTreeType("Oak", "dark green", "oak.png");
            TreeType pine = factory.getTreeType("Pine", "green", "pine.png");

            assertNotSame(oak, pine);
            assertEquals(2, factory.poolSize());
        }

        @Test
        @DisplayName("Colour difference alone is enough to produce a separate flyweight")
        void getTreeType_colorDifferenceProducesSeparateFlyweight() {
            factory.getTreeType("Birch", "light green", "birch.png");
            factory.getTreeType("Birch", "yellow", "birch.png");

            assertEquals(2, factory.poolSize());
        }

        @Test
        @DisplayName("Pool size reflects only distinct tree types, not total tree count")
        void poolSize_reflectsTypesNotTrees() {
            for (int i = 0; i < 1000; i++) {
                factory.getTreeType("Oak", "dark green", "oak.png");
            }
            assertEquals(1, factory.poolSize(),
                    "1000 requests for the same type must not grow the pool beyond 1");
        }

        @Test
        @DisplayName("getPool() returns an unmodifiable view")
        void getPool_isUnmodifiable() {
            factory.getTreeType("Oak", "dark green", "oak.png");
            assertThrows(UnsupportedOperationException.class,
                    () -> factory.getPool().put("x", null));
        }
    }

    // -------------------------------------------------------------------------
    // Tree context
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Tree context")
    class TreeTests {

        @Test
        @DisplayName("Tree stores its own extrinsic (x, y) position")
        void tree_storesExtrinsicPosition() {
            TreeType type = factory.getTreeType("Oak", "dark green", "oak.png");
            Tree tree = new Tree(42, 99, type);

            assertAll(
                    () -> assertEquals(42, tree.getX()),
                    () -> assertEquals(99, tree.getY())
            );
        }

        @Test
        @DisplayName("Two Trees with the same type share the same flyweight reference")
        void trees_withSameType_shareTheSameFlyweight() {
            TreeType type = factory.getTreeType("Oak", "dark green", "oak.png");
            Tree t1 = new Tree(10, 20, type);
            Tree t2 = new Tree(30, 40, type);

            assertSame(t1.getType(), t2.getType(),
                    "Both trees must reference the same shared TreeType flyweight");
        }

        @Test
        @DisplayName("Tree constructor throws NullPointerException for null type")
        void tree_throwsForNullType() {
            assertThrows(NullPointerException.class, () -> new Tree(0, 0, null));
        }
    }

    // -------------------------------------------------------------------------
    // Forest — integration
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Forest — integration")
    class ForestIntegration {

        @Test
        @DisplayName("plantTree() increases tree count")
        void plantTree_increasesTotalCount() {
            Forest forest = new Forest(factory);
            forest.plantTree(1, 1, "Oak", "dark green", "oak.png");
            forest.plantTree(2, 2, "Oak", "dark green", "oak.png");

            assertEquals(2, forest.treeCount());
        }

        @Test
        @DisplayName("1000 oaks share only 1 TreeType instance — massive memory saving")
        void massivePlanting_oneTypeForAllOaks() {
            Forest forest = new Forest(factory);

            for (int i = 0; i < 1000; i++) {
                forest.plantTree(i * 5, i * 3, "Oak", "dark green", "oak.png");
            }

            assertAll(
                    () -> assertEquals(1000, forest.treeCount()),
                    () -> assertEquals(1, factory.poolSize(),
                            "All 1000 oaks must share a single TreeType flyweight")
            );
        }

        @Test
        @DisplayName("Mixed forest with 3 types creates only 3 flyweights regardless of tree count")
        void mixedForest_createsOnlyAsManyFlyweightsAsTypes() {
            Forest forest = new Forest(factory);

            for (int i = 0; i < 500; i++) {
                forest.plantTree(i, 0, "Oak", "dark green", "oak.png");
                forest.plantTree(i, 10, "Pine", "green", "pine.png");
                forest.plantTree(i, 20, "Birch", "light green", "birch.png");
            }

            assertAll(
                    () -> assertEquals(1500, forest.treeCount()),
                    () -> assertEquals(3, factory.poolSize(),
                            "Three distinct species must result in exactly 3 flyweight objects")
            );
        }

        @Test
        @DisplayName("Forest constructor throws NullPointerException for null factory")
        void forest_throwsForNullFactory() {
            assertThrows(NullPointerException.class, () -> new Forest(null));
        }

        @Test
        @DisplayName("getTrees() returns an unmodifiable view")
        void getTrees_isUnmodifiable() {
            Forest forest = new Forest(factory);
            assertThrows(UnsupportedOperationException.class,
                    () -> forest.getTrees().add(null));
        }
    }
}
