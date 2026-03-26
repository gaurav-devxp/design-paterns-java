package dev.gaurav.patterns.structural.bridge;

/**
 * Implementor interface in the Bridge pattern.
 *
 * <p><b>Pattern:</b> Bridge (Implementor)
 *
 * <p><b>Intent:</b> Decouple an abstraction from its implementation so that the two can vary
 * independently. Unlike a simple inheritance hierarchy, Bridge replaces "is-a" with "has-a":
 * the abstraction <em>has</em> an implementor, rather than extending it.
 *
 * <p><b>Problem it solves:</b> Without Bridge, adding a new remote-control type and a new device
 * type leads to a combinatorial explosion of subclasses (2 remotes × 3 devices = 6 classes).
 * With Bridge you only need 2 + 3 = 5 classes, and they vary independently.
 *
 * <p><b>Key distinction from Strategy:</b> Bridge is a structural pattern applied at design time
 * to partition a large class hierarchy. Strategy is a behavioural pattern that swaps algorithms
 * at runtime; the intent is different even though both use composition.
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>You want to avoid a permanent binding between an abstraction and its implementation</li>
 *   <li>Both abstractions and implementations should be extensible via subclassing</li>
 *   <li>Changes in the implementation of an abstraction should have no impact on clients</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Increases overall complexity — adds an extra layer of indirection</li>
 *   <li>Clients must be aware of the implementor to inject it (often via a factory or DI)</li>
 * </ul>
 *
 * <p>Concrete devices: {@link Tv}, {@link Radio}.
 */
public interface Device {

    /** @return {@code true} if the device is currently switched on */
    boolean isEnabled();

    /** Powers the device on. */
    void enable();

    /** Powers the device off. */
    void disable();

    /**
     * Returns the current volume level.
     *
     * @return an integer in the range [0, 100]
     */
    int getVolume();

    /**
     * Sets the volume to the given level, clamped to [0, 100].
     *
     * @param volume the desired volume level
     */
    void setVolume(int volume);

    /**
     * Returns the current channel or station number.
     *
     * @return the current channel (1-based)
     */
    int getChannel();

    /**
     * Tunes to the given channel or station.
     *
     * @param channel the target channel (must be ≥ 1)
     */
    void setChannel(int channel);

    /**
     * Returns a formatted status string, suitable for logging or display.
     *
     * @return a human-readable status line
     */
    String getStatus();
}
