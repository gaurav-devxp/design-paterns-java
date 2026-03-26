package dev.gaurav.patterns.structural.facade;

/**
 * Subsystem class — dimmable room lights.
 */
public class Lights {

    private int brightness = 100;  // 0 = off, 100 = full

    public void dim(int level) {
        this.brightness = Math.clamp(level, 0, 100);
        System.out.printf("[Lights] Dimmed to %d%%%n", this.brightness);
    }

    public void on() {
        dim(100);
    }

    public void off() {
        dim(0);
    }

    public int getBrightness() { return brightness; }
}
