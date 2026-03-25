package dev.gaurav.patterns.creational.prototype;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Registry that stores pre-built {@link GameCharacter} prototypes and vends deep clones on demand.
 *
 * <p>In a game engine, character creation from scratch might be expensive (loading sprite sheets,
 * computing skill trees, initialising AI state). This registry holds one canonical prototype
 * per character archetype. When the game needs a new character, it calls {@link #getClone(String)}
 * to receive an independent deep copy in constant time — without re-running the expensive setup.
 *
 * <p><b>Key invariant:</b> {@link #getClone(String)} always returns a new, independent instance.
 * Callers may mutate the returned character (change name, add inventory items, level up) without
 * ever touching the stored prototype.
 */
public final class CharacterPrototypeRegistry {

    private final Map<String, GameCharacter> prototypes = new HashMap<>();

    /**
     * Registers a prototype under the given key.
     * Replaces any previously registered prototype for that key.
     *
     * @param key       the archetype identifier (e.g., "warrior", "mage")
     * @param prototype the canonical character instance to store
     * @throws IllegalArgumentException if key is null/blank or prototype is null
     */
    public void register(String key, GameCharacter prototype) {
        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException("key must not be null or blank");
        }
        Objects.requireNonNull(prototype, "prototype must not be null");
        prototypes.put(key, prototype);
    }

    /**
     * Returns a deep clone of the prototype registered under {@code key}.
     *
     * @param key the archetype identifier
     * @return a new, independent {@link GameCharacter} cloned from the stored prototype
     * @throws IllegalArgumentException if no prototype is registered for {@code key}
     */
    public GameCharacter getClone(String key) {
        GameCharacter prototype = prototypes.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException(
                    "No prototype registered for key: '%s'. Registered keys: %s"
                            .formatted(key, prototypes.keySet()));
        }
        return prototype.deepClone();
    }

    /**
     * Checks whether a prototype is registered for the given key.
     *
     * @param key the archetype identifier
     * @return {@code true} if a prototype exists for this key
     */
    public boolean isRegistered(String key) {
        return prototypes.containsKey(key);
    }

    /**
     * Returns an unmodifiable view of all registered archetype keys.
     *
     * @return set of registered keys
     */
    public Set<String> getRegisteredKeys() {
        return Collections.unmodifiableSet(prototypes.keySet());
    }

    /**
     * Removes a registered prototype.
     *
     * @param key the archetype identifier to remove
     */
    public void unregister(String key) {
        prototypes.remove(key);
    }

    /**
     * Returns the number of registered prototypes.
     *
     * @return prototype count
     */
    public int size() {
        return prototypes.size();
    }
}
