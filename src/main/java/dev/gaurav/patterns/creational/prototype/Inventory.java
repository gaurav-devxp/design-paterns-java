package dev.gaurav.patterns.creational.prototype;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * A mutable collection of items carried by a {@link GameCharacter}.
 *
 * <p>This class exists to demonstrate the deep-copy requirement of the Prototype pattern.
 * Because {@code Inventory} holds a mutable {@code List}, a shallow copy of
 * {@link GameCharacter} would leave both the original and the clone sharing the same
 * {@code Inventory} instance — mutations to one would silently affect the other.
 *
 * <p>The copy constructor ({@code new Inventory(other)}) creates an independent list,
 * ensuring the clone is fully autonomous.
 */
public final class Inventory {

    private final List<String> items;

    /**
     * Creates an empty inventory.
     */
    public Inventory() {
        this.items = new ArrayList<>();
    }

    /**
     * Deep-copy constructor. Creates a new {@code Inventory} with an independent copy
     * of all items from {@code other}.
     *
     * @param other the inventory to copy from
     */
    public Inventory(Inventory other) {
        Objects.requireNonNull(other, "source inventory must not be null");
        this.items = new ArrayList<>(other.items);
    }

    /**
     * Adds an item to this inventory.
     *
     * @param item the item name (must not be null or blank)
     */
    public void addItem(String item) {
        if (item == null || item.isBlank()) {
            throw new IllegalArgumentException("Item name must not be null or blank");
        }
        items.add(item);
    }

    /**
     * Removes the first occurrence of the specified item.
     *
     * @param item the item to remove
     * @return {@code true} if the item was found and removed
     */
    public boolean removeItem(String item) {
        return items.remove(item);
    }

    /**
     * Returns an unmodifiable view of the current item list.
     *
     * @return read-only list of items
     */
    public List<String> getItems() {
        return Collections.unmodifiableList(items);
    }

    /**
     * Returns the number of items in this inventory.
     *
     * @return item count
     */
    public int size() {
        return items.size();
    }

    /**
     * Returns whether this inventory contains a specific item.
     *
     * @param item the item to check for
     * @return {@code true} if the item is present
     */
    public boolean contains(String item) {
        return items.contains(item);
    }

    @Override
    public String toString() {
        return "Inventory" + items;
    }
}
