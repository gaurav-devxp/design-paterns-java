package dev.gaurav.patterns.creational.prototype;

import java.util.Objects;

/**
 * Abstract prototype for game characters.
 *
 * <p>A {@code GameCharacter} encapsulates the base statistics of a playable character class.
 * Constructing a character from scratch might be expensive (loading assets, computing skill trees,
 * fetching initial stats from a database). The Prototype pattern lets us pre-build a set of
 * "archetype" characters and clone them efficiently whenever a new instance is needed.
 *
 * <p><b>Deep Copy Strategy:</b> Rather than relying on {@link Object#clone()} (which performs a
 * shallow copy and requires catching {@link CloneNotSupportedException}), this class uses a
 * <em>protected copy constructor</em>. Subclasses chain to it via {@code super(other)} and copy
 * their own additional fields. This approach is explicit, type-safe, and avoids the pitfalls of
 * the {@code Cloneable} mechanism.
 */
public abstract class GameCharacter implements Prototype<GameCharacter> {

    private String name;
    private int health;
    private int maxHealth;
    private int attackPower;
    private int defense;
    private int level;
    private final String characterClass;
    private final Inventory inventory;

    /**
     * Primary constructor — used to create the prototype archetype.
     *
     * @param name           the character's display name
     * @param health         starting health points
     * @param attackPower    base attack power
     * @param defense        base defense rating
     * @param characterClass the class name (e.g., "Warrior", "Mage")
     */
    protected GameCharacter(String name, int health, int attackPower, int defense,
                            String characterClass) {
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.health = health;
        this.maxHealth = health;
        this.attackPower = attackPower;
        this.defense = defense;
        this.level = 1;
        this.characterClass = Objects.requireNonNull(characterClass, "characterClass must not be null");
        this.inventory = new Inventory();
    }

    /**
     * Deep-copy constructor — used by {@link #deepClone()} in all subclasses.
     *
     * <p>The {@link Inventory} is deep-copied so the clone's inventory is fully independent.
     *
     * @param other the character to copy
     */
    protected GameCharacter(GameCharacter other) {
        Objects.requireNonNull(other, "source character must not be null");
        this.name = other.name;
        this.health = other.health;
        this.maxHealth = other.maxHealth;
        this.attackPower = other.attackPower;
        this.defense = other.defense;
        this.level = other.level;
        this.characterClass = other.characterClass;
        this.inventory = new Inventory(other.inventory);   // ← deep copy
    }

    // -------------------------------------------------------------------------
    // Business methods
    // -------------------------------------------------------------------------

    public void takeDamage(int damage) {
        this.health = Math.max(0, health - Math.max(0, damage - defense));
    }

    public void heal(int amount) {
        this.health = Math.min(maxHealth, health + Math.max(0, amount));
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void addToInventory(String item) {
        inventory.addItem(item);
    }

    public void levelUp() {
        level++;
        maxHealth += 10;
        health = maxHealth;
        attackPower += 5;
        defense += 3;
    }

    // -------------------------------------------------------------------------
    // Accessors
    // -------------------------------------------------------------------------

    public String getName() { return name; }
    public void setName(String name) { this.name = Objects.requireNonNull(name); }

    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getAttackPower() { return attackPower; }
    public int getDefense() { return defense; }
    public int getLevel() { return level; }
    public String getCharacterClass() { return characterClass; }
    public Inventory getInventory() { return inventory; }

    @Override
    public String toString() {
        return "%s [%s] HP:%d/%d ATK:%d DEF:%d LVL:%d Inventory:%s"
                .formatted(name, characterClass, health, maxHealth,
                           attackPower, defense, level, inventory);
    }
}
