package dev.gaurav.patterns.creational.singleton;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Singleton pattern implementation: {@link ConfigurationManager}.
 */
@DisplayName("Singleton: ConfigurationManager")
class ConfigurationManagerTest {

    @Test
    @DisplayName("getInstance() returns a non-null instance")
    void getInstance_shouldReturnNonNull() {
        assertNotNull(ConfigurationManager.getInstance());
    }

    @Test
    @DisplayName("getInstance() always returns the exact same object reference")
    void getInstance_shouldReturnSameReference() {
        ConfigurationManager first = ConfigurationManager.getInstance();
        ConfigurationManager second = ConfigurationManager.getInstance();

        assertSame(first, second,
                "Two calls to getInstance() must return the identical object");
    }

    @Test
    @DisplayName("Default properties are loaded on first access")
    void getInstance_shouldHaveDefaultProperties() {
        ConfigurationManager config = ConfigurationManager.getInstance();

        assertEquals("Design Patterns Reference", config.getProperty("app.name"));
        assertEquals("1.0.0", config.getProperty("app.version"));
        assertEquals("production", config.getProperty("app.environment"));
    }

    @Test
    @DisplayName("setProperty() and getProperty() persist the value")
    void setAndGetProperty_shouldPersistValue() {
        ConfigurationManager config = ConfigurationManager.getInstance();
        String uniqueKey = "test.singleton.unique." + System.nanoTime();

        config.setProperty(uniqueKey, "hello");

        assertEquals("hello", config.getProperty(uniqueKey));
    }

    @Test
    @DisplayName("getProperty() with default returns defaultValue for missing keys")
    void getProperty_withDefaultValue_shouldReturnDefaultForMissingKey() {
        ConfigurationManager config = ConfigurationManager.getInstance();

        String result = config.getProperty("key.that.does.not.exist", "fallback");

        assertEquals("fallback", result);
    }

    @Test
    @DisplayName("getProperty() with default returns actual value for existing keys")
    void getProperty_withDefaultValue_shouldReturnActualValueWhenPresent() {
        ConfigurationManager config = ConfigurationManager.getInstance();

        String result = config.getProperty("app.name", "fallback");

        assertEquals("Design Patterns Reference", result);
    }

    @Test
    @DisplayName("containsProperty() returns true for known keys")
    void containsProperty_shouldReturnTrueForExistingKey() {
        assertTrue(ConfigurationManager.getInstance().containsProperty("app.name"));
    }

    @Test
    @DisplayName("containsProperty() returns false for unknown keys")
    void containsProperty_shouldReturnFalseForMissingKey() {
        assertFalse(ConfigurationManager.getInstance().containsProperty("key.definitely.missing"));
    }

    @Test
    @DisplayName("removeProperty() removes the key")
    void removeProperty_shouldRemoveKey() {
        ConfigurationManager config = ConfigurationManager.getInstance();
        String uniqueKey = "test.remove." + System.nanoTime();
        config.setProperty(uniqueKey, "value");

        config.removeProperty(uniqueKey);

        assertFalse(config.containsProperty(uniqueKey));
        assertNull(config.getProperty(uniqueKey));
    }

    @Test
    @DisplayName("getAllProperties() returns an unmodifiable map")
    void getAllProperties_shouldReturnUnmodifiableMap() {
        Map<String, String> properties = ConfigurationManager.getInstance().getAllProperties();

        assertThrows(UnsupportedOperationException.class,
                () -> properties.put("immutability.test", "value"));
    }

    @Test
    @DisplayName("setProperty() throws IllegalArgumentException for null key")
    void setProperty_shouldThrowForNullKey() {
        assertThrows(IllegalArgumentException.class,
                () -> ConfigurationManager.getInstance().setProperty(null, "value"));
    }

    @Test
    @DisplayName("setProperty() throws IllegalArgumentException for blank key")
    void setProperty_shouldThrowForBlankKey() {
        assertThrows(IllegalArgumentException.class,
                () -> ConfigurationManager.getInstance().setProperty("   ", "value"));
    }

    @Test
    @DisplayName("getInstance() returns the same object under concurrent access from 100 threads")
    void getInstance_shouldBeSingletonUnderConcurrentAccess() throws InterruptedException {
        int threadCount = 100;
        Set<ConfigurationManager> instances = ConcurrentHashMap.newKeySet();
        CountDownLatch startLatch = new CountDownLatch(1);
        CountDownLatch doneLatch = new CountDownLatch(threadCount);

        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        for (int i = 0; i < threadCount; i++) {
            executor.submit(() -> {
                try {
                    startLatch.await();   // all threads start simultaneously
                    instances.add(ConfigurationManager.getInstance());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    doneLatch.countDown();
                }
            });
        }

        startLatch.countDown();   // release all threads at once
        doneLatch.await();
        executor.shutdown();

        assertEquals(1, instances.size(),
                "All 100 threads must obtain the same singleton instance");
    }
}
