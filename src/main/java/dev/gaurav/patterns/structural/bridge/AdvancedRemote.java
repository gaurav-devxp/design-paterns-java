package dev.gaurav.patterns.structural.bridge;

/**
 * Refined Abstraction — an advanced remote control with additional features.
 *
 * <p>Extends {@link RemoteControl} to add mute and direct-channel-select capabilities.
 * Crucially, it does so <em>without modifying the {@link Device} interface</em> or any
 * existing device implementation — demonstrating the Open/Closed Principle enabled by Bridge.
 */
public class AdvancedRemote extends RemoteControl {

    private int volumeBeforeMute = 0;
    private boolean muted = false;

    /**
     * @param device the device this remote controls
     */
    public AdvancedRemote(Device device) {
        super(device);
    }

    /**
     * Mutes the device by saving the current volume and setting it to 0.
     * A second call restores the saved volume (unmute).
     */
    public void mute() {
        if (muted) {
            device.setVolume(volumeBeforeMute);
            muted = false;
        } else {
            volumeBeforeMute = device.getVolume();
            device.setVolume(0);
            muted = true;
        }
    }

    /**
     * Tunes directly to the specified channel.
     *
     * @param channel the target channel (must be ≥ 1)
     */
    public void setChannel(int channel) {
        device.setChannel(channel);
    }

    /** @return {@code true} if the device is currently muted */
    public boolean isMuted() {
        return muted;
    }
}
