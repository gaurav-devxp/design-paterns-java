package dev.gaurav.patterns.creational.prototype;

/**
 * Concrete Prototype: a spellcaster with high attack power but lower defense.
 *
 * <p>Mages deal burst magical damage and possess a mana pool for casting spells.
 * The {@code manaPoints} field is Mage-specific and is preserved in deep clones.
 */
public final class Mage extends GameCharacter {

    private int manaPoints;
    private final int maxManaPoints;
    private final int spellPower;

    /**
     * Creates the Mage archetype with canonical base statistics.
     *
     * @param name the mage's display name
     */
    public Mage(String name) {
        super(name, 80, 120, 20, "Mage");
        this.maxManaPoints = 200;
        this.manaPoints = 200;
        this.spellPower = 150;
    }

    /**
     * Deep-copy constructor.
     *
     * @param other the mage to copy
     */
    private Mage(Mage other) {
        super(other);
        this.manaPoints = other.manaPoints;
        this.maxManaPoints = other.maxManaPoints;
        this.spellPower = other.spellPower;
    }

    @Override
    public Mage deepClone() {
        return new Mage(this);
    }

    public void castSpell(int manaCost) {
        if (manaPoints < manaCost) {
            throw new IllegalStateException("Insufficient mana: need %d, have %d".formatted(manaCost, manaPoints));
        }
        manaPoints -= manaCost;
    }

    public void restoreMana(int amount) {
        manaPoints = Math.min(maxManaPoints, manaPoints + Math.max(0, amount));
    }

    public int getManaPoints() { return manaPoints; }
    public int getMaxManaPoints() { return maxManaPoints; }
    public int getSpellPower() { return spellPower; }
}
