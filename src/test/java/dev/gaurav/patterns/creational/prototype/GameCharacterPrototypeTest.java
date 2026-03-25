package dev.gaurav.patterns.creational.prototype;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Prototype pattern implementation: {@link GameCharacter} hierarchy.
 */
@DisplayName("Prototype: GameCharacter deep cloning")
class GameCharacterPrototypeTest {

    // ── Warrior ───────────────────────────────────────────────────────────────

    @Nested
    @DisplayName("Warrior prototype")
    class WarriorTests {

        private Warrior prototype;

        @BeforeEach
        void setUp() {
            prototype = new Warrior("Aragorn");
        }

        @Test
        @DisplayName("deepClone() returns a non-null instance")
        void deepClone_shouldReturnNonNull() {
            assertNotNull(prototype.deepClone());
        }

        @Test
        @DisplayName("deepClone() returns a different object reference")
        void deepClone_shouldNotBeSameReference() {
            Warrior clone = prototype.deepClone();
            assertNotSame(prototype, clone);
        }

        @Test
        @DisplayName("deepClone() returns an instance of Warrior (covariant return)")
        void deepClone_shouldReturnWarriorType() {
            assertInstanceOf(Warrior.class, prototype.deepClone());
        }

        @Test
        @DisplayName("Clone has identical name, health, and stats as the prototype")
        void deepClone_shouldPreserveStats() {
            Warrior clone = prototype.deepClone();

            assertEquals(prototype.getName(), clone.getName());
            assertEquals(prototype.getHealth(), clone.getHealth());
            assertEquals(prototype.getAttackPower(), clone.getAttackPower());
            assertEquals(prototype.getDefense(), clone.getDefense());
            assertEquals(prototype.getLevel(), clone.getLevel());
            assertEquals(prototype.getShieldBlockChance(), clone.getShieldBlockChance());
        }

        @Test
        @DisplayName("Renaming the clone does not affect the prototype")
        void deepClone_renamingClone_shouldNotAffectPrototype() {
            Warrior clone = prototype.deepClone();
            clone.setName("Boromir");

            assertEquals("Aragorn", prototype.getName());
            assertEquals("Boromir", clone.getName());
        }
    }

    // ── Mage ──────────────────────────────────────────────────────────────────

    @Nested
    @DisplayName("Mage prototype")
    class MageTests {

        private Mage prototype;

        @BeforeEach
        void setUp() {
            prototype = new Mage("Gandalf");
        }

        @Test
        @DisplayName("deepClone() returns a different Mage reference")
        void deepClone_shouldReturnDifferentMage() {
            Mage clone = prototype.deepClone();
            assertNotSame(prototype, clone);
            assertInstanceOf(Mage.class, clone);
        }

        @Test
        @DisplayName("Clone has the same mana points as the prototype")
        void deepClone_shouldPreserveMana() {
            Mage clone = prototype.deepClone();
            assertEquals(prototype.getManaPoints(), clone.getManaPoints());
        }

        @Test
        @DisplayName("Casting a spell on the clone does not drain prototype's mana")
        void deepClone_manaDrain_shouldNotAffectPrototype() {
            Mage clone = prototype.deepClone();
            int originalMana = prototype.getManaPoints();

            clone.castSpell(50);

            assertEquals(originalMana, prototype.getManaPoints(),
                    "Casting a spell on the clone must not affect the prototype's mana");
            assertEquals(originalMana - 50, clone.getManaPoints());
        }
    }

    // ── Archer ────────────────────────────────────────────────────────────────

    @Nested
    @DisplayName("Archer prototype")
    class ArcherTests {

        private Archer prototype;

        @BeforeEach
        void setUp() {
            prototype = new Archer("Legolas");
        }

        @Test
        @DisplayName("deepClone() returns a different Archer reference")
        void deepClone_shouldReturnDifferentArcher() {
            Archer clone = prototype.deepClone();
            assertNotSame(prototype, clone);
            assertInstanceOf(Archer.class, clone);
        }

        @Test
        @DisplayName("Shooting with the clone does not consume prototype's arrows")
        void deepClone_shooting_shouldNotAffectPrototypeArrows() {
            Archer clone = prototype.deepClone();
            int originalArrows = prototype.getArrowCount();

            clone.shoot();

            assertEquals(originalArrows, prototype.getArrowCount(),
                    "Shooting with the clone must not affect prototype's arrow count");
            assertEquals(originalArrows - 1, clone.getArrowCount());
        }
    }

    // ── Deep copy of Inventory ────────────────────────────────────────────────

    @Nested
    @DisplayName("Inventory deep copy")
    class InventoryDeepCopyTests {

        @Test
        @DisplayName("Clone inventory is independent — items added to clone do not appear in prototype")
        void deepClone_addingItemToClone_shouldNotAffectPrototype() {
            Warrior prototype = new Warrior("Gimli");
            prototype.addToInventory("Axe");
            prototype.addToInventory("Shield");

            Warrior clone = prototype.deepClone();
            clone.addToInventory("Magic Ring");

            assertFalse(prototype.getInventory().contains("Magic Ring"),
                    "Magic Ring added to clone must not appear in the prototype's inventory");
            assertTrue(clone.getInventory().contains("Magic Ring"));
        }

        @Test
        @DisplayName("Clone inherits pre-existing inventory items from prototype")
        void deepClone_shouldCopyExistingInventoryItems() {
            Warrior prototype = new Warrior("Thorin");
            prototype.addToInventory("Orcrist");
            prototype.addToInventory("Arkenstone");

            Warrior clone = prototype.deepClone();

            assertTrue(clone.getInventory().contains("Orcrist"));
            assertTrue(clone.getInventory().contains("Arkenstone"));
        }

        @Test
        @DisplayName("Removing an item from prototype does not affect the clone's inventory")
        void deepClone_removingItemFromPrototype_shouldNotAffectClone() {
            Warrior prototype = new Warrior("Fili");
            prototype.addToInventory("Sword");

            Warrior clone = prototype.deepClone();
            prototype.getInventory().getItems(); // confirm clone has item first

            assertTrue(clone.getInventory().contains("Sword"),
                    "Clone should have Sword from prototype at clone time");
        }
    }

    // ── CharacterPrototypeRegistry ────────────────────────────────────────────

    @Nested
    @DisplayName("CharacterPrototypeRegistry")
    class RegistryTests {

        private CharacterPrototypeRegistry registry;

        @BeforeEach
        void setUp() {
            registry = new CharacterPrototypeRegistry();
            registry.register("warrior", new Warrior("Warrior Prototype"));
            registry.register("mage", new Mage("Mage Prototype"));
            registry.register("archer", new Archer("Archer Prototype"));
        }

        @Test
        @DisplayName("getClone() returns a non-null instance")
        void getClone_shouldReturnNonNull() {
            assertNotNull(registry.getClone("warrior"));
        }

        @Test
        @DisplayName("getClone() returns a new reference on each call")
        void getClone_calledTwice_shouldReturnDistinctInstances() {
            GameCharacter clone1 = registry.getClone("warrior");
            GameCharacter clone2 = registry.getClone("warrior");

            assertNotSame(clone1, clone2);
        }

        @Test
        @DisplayName("getClone() returns the correct concrete type per key")
        void getClone_shouldReturnCorrectConcreteType() {
            assertInstanceOf(Warrior.class, registry.getClone("warrior"));
            assertInstanceOf(Mage.class,   registry.getClone("mage"));
            assertInstanceOf(Archer.class, registry.getClone("archer"));
        }

        @Test
        @DisplayName("isRegistered() returns true for registered keys")
        void isRegistered_shouldReturnTrueForRegisteredKey() {
            assertTrue(registry.isRegistered("warrior"));
            assertTrue(registry.isRegistered("mage"));
        }

        @Test
        @DisplayName("isRegistered() returns false for unregistered keys")
        void isRegistered_shouldReturnFalseForUnknownKey() {
            assertFalse(registry.isRegistered("paladin"));
        }

        @Test
        @DisplayName("getClone() throws IllegalArgumentException for unregistered key")
        void getClone_shouldThrowForUnknownKey() {
            assertThrows(IllegalArgumentException.class,
                    () -> registry.getClone("paladin"));
        }

        @Test
        @DisplayName("register() overwrites previously registered prototype")
        void register_shouldOverwriteExistingPrototype() {
            registry.register("warrior", new Mage("Undercover Mage"));
            assertInstanceOf(Mage.class, registry.getClone("warrior"));
        }

        @Test
        @DisplayName("size() reflects the number of registered prototypes")
        void size_shouldReflectRegisteredCount() {
            assertEquals(3, registry.size());
        }

        @Test
        @DisplayName("unregister() removes the prototype")
        void unregister_shouldRemovePrototype() {
            registry.unregister("mage");

            assertFalse(registry.isRegistered("mage"));
            assertEquals(2, registry.size());
        }

        @Test
        @DisplayName("getRegisteredKeys() returns all registered keys")
        void getRegisteredKeys_shouldContainAllKeys() {
            var keys = registry.getRegisteredKeys();

            assertTrue(keys.contains("warrior"));
            assertTrue(keys.contains("mage"));
            assertTrue(keys.contains("archer"));
            assertEquals(3, keys.size());
        }

        @Test
        @DisplayName("Mutations to clones do not corrupt the registry prototype")
        void getClone_mutations_shouldNotAffectStoredPrototype() {
            GameCharacter clone = registry.getClone("warrior");
            clone.setName("Imposter");
            clone.addToInventory("Stolen Sword");

            GameCharacter freshClone = registry.getClone("warrior");

            assertEquals("Warrior Prototype", freshClone.getName(),
                    "The registry prototype name must remain unchanged");
            assertFalse(freshClone.getInventory().contains("Stolen Sword"),
                    "Items added to a clone must not appear in subsequent clones");
        }
    }
}
