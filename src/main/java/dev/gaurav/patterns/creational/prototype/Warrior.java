package dev.gaurav.patterns.creational.prototype;

/**
 * Concrete Prototype: a melee fighter with high health and defense.
 *
 * <p>Warriors are durable frontline fighters who rely on their shield to block incoming attacks.
 * The {@code shieldBlockChance} is a Warrior-specific field that must also be copied in
 * {@link #deepClone()}, demonstrating that subclasses extend the copy constructor chain.
 */
public final class Warrior extends GameCharacter {

    private final int shieldBlockChance;

    /**
     * Creates the Warrior archetype with canonical base statistics.
     *
     * @param name the warrior's display name
     */
    public Warrior(String name) {
        super(name, 150, 80, 50, "Warrior");
        this.shieldBlockChance = 30;
    }

    /**
     * Deep-copy constructor. Chains to {@link GameCharacter#GameCharacter(GameCharacter)}
     * and copies the Warrior-specific {@code shieldBlockChance} field.
     *
     * @param other the warrior to copy
     */
    private Warrior(Warrior other) {
        super(other);
        this.shieldBlockChance = other.shieldBlockChance;
    }

    /**
     * Returns a new {@code Warrior} that is an independent deep copy of this one.
     * Covariant return type allows callers to work with the concrete type directly.
     *
     * @return a deep clone of this warrior
     */
    @Override
    public Warrior deepClone() {
        return new Warrior(this);
    }

    public int getShieldBlockChance() {
        return shieldBlockChance;
    }
}
