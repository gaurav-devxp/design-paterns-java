package dev.gaurav.patterns.structural.bridge;

/**
 * Concrete Implementor — an FM/AM radio.
 */
public class Radio implements Device {

    private boolean enabled = false;
    private int volume = 20;
    private int channel = 1;

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public void enable() {
        this.enabled = true;
        System.out.println("[Radio] Powered ON");
    }

    @Override
    public void disable() {
        this.enabled = false;
        System.out.println("[Radio] Powered OFF");
    }

    @Override
    public int getVolume() {
        return volume;
    }

    @Override
    public void setVolume(int volume) {
        this.volume = Math.clamp(volume, 0, 100);
        System.out.printf("[Radio] Volume set to %d%n", this.volume);
    }

    @Override
    public int getChannel() {
        return channel;
    }

    @Override
    public void setChannel(int channel) {
        if (channel < 1) {
            throw new IllegalArgumentException("channel must be >= 1");
        }
        this.channel = channel;
        System.out.printf("[Radio] Tuned to station %d%n", this.channel);
    }

    @Override
    public String getStatus() {
        return "Radio | power=%s | volume=%d | station=%d"
                .formatted(enabled ? "ON" : "OFF", volume, channel);
    }
}
