package dev.gaurav.patterns.structural.facade;

/**
 * Subsystem class — a surround-sound system.
 */
public class SoundSystem {

    private boolean on = false;
    private int volume = 0;
    private String mode = "STEREO";

    public void on() {
        this.on = true;
        System.out.println("[SoundSystem] Powered on");
    }

    public void off() {
        this.on = false;
        System.out.println("[SoundSystem] Powered off");
    }

    public void setVolume(int volume) {
        this.volume = Math.clamp(volume, 0, 100);
        System.out.printf("[SoundSystem] Volume set to %d%n", this.volume);
    }

    public void setSurroundMode(String mode) {
        this.mode = mode;
        System.out.printf("[SoundSystem] Mode set to %s%n", mode);
    }

    public boolean isOn() { return on; }
    public int getVolume() { return volume; }
    public String getMode() { return mode; }
}
