package dev.gaurav.patterns.structural.bridge;

import java.util.Objects;

/**
 * Abstraction in the Bridge pattern — a basic remote control.
 *
 * <p>The remote holds a reference to a {@link Device} (the implementor) injected at construction
 * time. It delegates all low-level device operations to that implementor, while defining the
 * higher-level operations that the user actually interacts with.
 *
 * <p>Subclasses ({@link AdvancedRemote}) extend the abstraction without touching any device code.
 * New device types ({@link Tv}, {@link Radio}) extend the implementor hierarchy independently.
 * The two hierarchies are decoupled via the {@link Device} interface — the "bridge".
 */
public class RemoteControl {

    protected final Device device;

    /**
     * @param device the device this remote controls (must not be null)
     */
    public RemoteControl(Device device) {
        this.device = Objects.requireNonNull(device, "device must not be null");
    }

    /** Toggles the device power state. */
    public void togglePower() {
        if (device.isEnabled()) {
            device.disable();
        } else {
            device.enable();
        }
    }

    /** Decreases the device volume by 10, clamped to 0. */
    public void volumeDown() {
        device.setVolume(device.getVolume() - 10);
    }

    /** Increases the device volume by 10, clamped to 100. */
    public void volumeUp() {
        device.setVolume(device.getVolume() + 10);
    }

    /** Moves to the previous channel (minimum 1). */
    public void channelDown() {
        if (device.getChannel() > 1) {
            device.setChannel(device.getChannel() - 1);
        }
    }

    /** Advances to the next channel. */
    public void channelUp() {
        device.setChannel(device.getChannel() + 1);
    }

    /** Returns the current device status. */
    public String status() {
        return device.getStatus();
    }

    /** Returns the underlying device, allowing access to device-specific state in tests. */
    public Device getDevice() {
        return device;
    }
}
