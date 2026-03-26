package dev.gaurav.patterns.structural.facade;

import java.util.Optional;

/**
 * Subsystem class — a Blu-ray disc player.
 */
public class BluRayPlayer {

    private boolean on = false;
    private String currentMovie = null;

    public void on() {
        this.on = true;
        System.out.println("[BluRay] Powered on");
    }

    public void off() {
        this.on = false;
        this.currentMovie = null;
        System.out.println("[BluRay] Powered off");
    }

    public void play(String movie) {
        this.currentMovie = movie;
        System.out.printf("[BluRay] Playing '%s'%n", movie);
    }

    public void stop() {
        System.out.printf("[BluRay] Stopped '%s'%n", currentMovie);
        this.currentMovie = null;
    }

    public boolean isOn() { return on; }
    public Optional<String> getCurrentMovie() { return Optional.ofNullable(currentMovie); }
}
