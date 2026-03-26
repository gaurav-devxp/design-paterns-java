package dev.gaurav.patterns.structural.flyweight;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Flyweight Factory — manages the pool of shared {@link TreeType} instances.
 *
 * <p>When a client requests a {@link TreeType}, the factory first checks its internal cache.
 * If a matching instance already exists it is returned directly (shared); only if one does
 * not exist is a new {@link TreeType} created and stored. This ensures that identical tree
 * types are never duplicated in memory.
 *
 * <p>The cache key is composed of the three intrinsic fields ({@code name}, {@code color},
 * {@code texture}) joined by a separator, guaranteeing uniqueness for any combination.
 */
public final class TreeTypeFactory {

    private static final String KEY_SEPARATOR = "::";
    private final Map<String, TreeType> cache = new HashMap<>();

    /**
     * Returns a shared {@link TreeType} for the given intrinsic state, creating one if
     * it does not yet exist in the pool.
     *
     * @param name    species name
     * @param color   foliage colour
     * @param texture texture identifier
     * @return a cached or newly created {@link TreeType}
     */
    public TreeType getTreeType(String name, String color, String texture) {
        String key = name + KEY_SEPARATOR + color + KEY_SEPARATOR + texture;
        return cache.computeIfAbsent(key, k -> {
            System.out.printf("[Factory] Creating new TreeType: %s%n", key);
            return new TreeType(name, color, texture);
        });
    }

    /**
     * Returns the number of distinct {@link TreeType} instances currently in the pool.
     *
     * @return pool size (useful for verifying sharing in tests)
     */
    public int poolSize() {
        return cache.size();
    }

    /**
     * Returns an unmodifiable view of the current pool, keyed by cache key.
     *
     * @return read-only map of cached flyweights
     */
    public Map<String, TreeType> getPool() {
        return Collections.unmodifiableMap(cache);
    }
}
