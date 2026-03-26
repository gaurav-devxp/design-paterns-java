package dev.gaurav.patterns.structural.facade;

/**
 * Subsystem class — a smart TV with its own complex startup sequence.
 */
public class Television {

    private boolean on = false;
    private String input = "HDMI 1";

    public void on() {
        this.on = true;
        System.out.println("[TV] Powered on");
    }

    public void off() {
        this.on = false;
        System.out.println("[TV] Powered off");
    }

    public void setInput(String input) {
        this.input = input;
        System.out.printf("[TV] Input switched to %s%n", input);
    }

    public boolean isOn() { return on; }
    public String getInput() { return input; }
}
