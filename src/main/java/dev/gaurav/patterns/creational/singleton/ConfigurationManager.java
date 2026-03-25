package dev.gaurav.patterns.creational.singleton;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Thread-safe Singleton that manages application-wide configuration properties.
 *
 * <p><b>Pattern:</b> Singleton
 *
 * <p><b>Intent:</b> Ensure a class has only one instance and provide a global point of access to it.
 *
 * <p><b>Implementation:</b> Uses the Initialization-on-Demand Holder idiom (Bill Pugh Singleton).
 * The JVM guarantees that class initialization is both lazy and thread-safe without any explicit
 * synchronization. This is the preferred approach in modern Java.
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>Exactly one object is needed to coordinate actions across the system</li>
 *   <li>The single instance should be extensible by subclassing (use with caution)</li>
 *   <li>Global access to a shared resource is required (e.g., configuration, connection pool)</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Violates the Single Responsibility Principle (controls its own lifecycle)</li>
 *   <li>Makes unit testing harder (global mutable state)</li>
 *   <li>Can mask bad design (hidden dependencies)</li>
 * </ul>
 */
public final class ConfigurationManager {

    private final Map<String, String> properties;

    private ConfigurationManager() {
        properties = new HashMap<>();
        loadDefaults();
    }

    private void loadDefaults() {
        properties.put("app.name", "Design Patterns Reference");
        properties.put("app.version", "1.0.0");
        properties.put("app.environment", "production");
        properties.put("db.pool.size", "10");
        properties.put("cache.ttl.seconds", "3600");
        properties.put("log.level", "INFO");
    }

    /**
     * The Holder class is not loaded until {@code getInstance()} is called.
     * The JVM guarantees that this class is initialized atomically, providing
     * thread-safety without the overhead of synchronization on every access.
     */
    private static final class Holder {
        private static final ConfigurationManager INSTANCE = new ConfigurationManager();

        private Holder() {}
    }

    /**
     * Returns the single instance of {@code ConfigurationManager}.
     * Lazy initialization is guaranteed by the JVM class loader mechanism.
     *
     * @return the singleton instance
     */
    public static ConfigurationManager getInstance() {
        return Holder.INSTANCE;
    }

    /**
     * Retrieves a configuration property by key.
     *
     * @param key the property key
     * @return the property value, or {@code null} if not found
     */
    public String getProperty(String key) {
        return properties.get(key);
    }

    /**
     * Retrieves a configuration property, returning a default if not found.
     *
     * @param key          the property key
     * @param defaultValue the fallback value
     * @return the property value, or {@code defaultValue} if not found
     */
    public String getProperty(String key, String defaultValue) {
        return properties.getOrDefault(key, defaultValue);
    }

    /**
     * Sets or overrides a configuration property.
     *
     * @param key   the property key (must not be null or blank)
     * @param value the property value
     * @throws IllegalArgumentException if key is null or blank
     */
    public void setProperty(String key, String value) {
        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException("Property key must not be null or blank");
        }
        properties.put(key, value);
    }

    /**
     * Removes a configuration property.
     *
     * @param key the property key to remove
     */
    public void removeProperty(String key) {
        properties.remove(key);
    }

    /**
     * Returns an unmodifiable view of all configuration properties.
     *
     * @return an unmodifiable map of all properties
     */
    public Map<String, String> getAllProperties() {
        return Collections.unmodifiableMap(properties);
    }

    /**
     * Checks whether a property exists.
     *
     * @param key the property key
     * @return {@code true} if the key exists
     */
    public boolean containsProperty(String key) {
        return properties.containsKey(key);
    }
}
