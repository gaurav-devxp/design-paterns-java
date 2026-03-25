package dev.gaurav.patterns.creational.prototype;

/**
 * Prototype interface that all cloneable objects must implement.
 *
 * <p><b>Pattern:</b> Prototype
 *
 * <p><b>Intent:</b> Specify the kinds of objects to create using a prototypical instance,
 * and create new objects by copying this prototype.
 *
 * <p>This interface is preferred over {@link java.lang.Cloneable} because:
 * <ul>
 *   <li>{@code java.lang.Cloneable} is a marker interface with no methods — the clone contract
 *       is implicit and easy to violate</li>
 *   <li>This interface makes the cloning contract explicit and type-safe via generics</li>
 *   <li>The method name {@code deepClone()} communicates intent clearly: all nested mutable
 *       objects are also copied, preventing aliasing bugs</li>
 * </ul>
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>Object creation is expensive (e.g., reading from a database, parsing a file) and
 *       you want to avoid repeating that cost for structurally similar instances</li>
 *   <li>The system should be independent of how its products are created, composed, and
 *       represented</li>
 *   <li>Instances of a class can have only one of a few different combinations of state
 *       — it may be more convenient to install a corresponding number of prototypes and
 *       clone them rather than instantiating the class manually</li>
 * </ul>
 *
 * @param <T> the type returned by the deep clone operation
 */
public interface Prototype<T> {

    /**
     * Creates and returns a deep copy of this object.
     * All mutable nested objects must be independently copied so that modifying the
     * clone does not affect the original (and vice versa).
     *
     * @return a new instance with the same data as this object
     */
    T deepClone();
}
