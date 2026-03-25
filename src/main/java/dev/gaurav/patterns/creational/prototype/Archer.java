package dev.gaurav.patterns.creational.prototype;

/**
 * Concrete Prototype: a ranged fighter with high agility and critical strike capability.
 *
 * <p>Archers deal consistent ranged damage and can perform critical strikes.
 * The {@code criticalStrikeChance} and {@code arrowCount} fields are Archer-specific.
 */
public final class Archer extends GameCharacter {

    private final int criticalStrikeChance;
    private int arrowCount;

    /**
     * Creates the Archer archetype with canonical base statistics.
     *
     * @param name the archer's display name
     */
    public Archer(String name) {
        super(name, 100, 100, 30, "Archer");
        this.criticalStrikeChance = 25;
        this.arrowCount = 30;
    }

    /**
     * Deep-copy constructor.
     *
     * @param other the archer to copy
     */
    private Archer(Archer other) {
        super(other);
        this.criticalStrikeChance = other.criticalStrikeChance;
        this.arrowCount = other.arrowCount;
    }

    @Override
    public Archer deepClone() {
        return new Archer(this);
    }

    public void shoot() {
        if (arrowCount <= 0) {
            throw new IllegalStateException("No arrows remaining");
        }
        arrowCount--;
    }

    public void replenishArrows(int count) {
        if (count < 0) throw new IllegalArgumentException("count must be non-negative");
        arrowCount += count;
    }

    public int getCriticalStrikeChance() { return criticalStrikeChance; }
    public int getArrowCount() { return arrowCount; }
}
