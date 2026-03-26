package dev.gaurav.patterns.behavioral.mediator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Abstract Colleague — an aircraft that communicates exclusively through the mediator.
 *
 * <p>No aircraft holds a direct reference to another aircraft. All coordination goes
 * through the {@link AirTrafficControl} mediator injected at construction time.
 */
public abstract class Aircraft {

    private final String callSign;
    private final AirTrafficControl tower;
    private final List<String> receivedMessages = new ArrayList<>();
    private boolean airborne = false;

    /**
     * @param callSign unique identifier (e.g., "BA-247")
     * @param tower    the control tower this aircraft communicates through
     */
    protected Aircraft(String callSign, AirTrafficControl tower) {
        this.callSign = Objects.requireNonNull(callSign, "callSign must not be null");
        this.tower = Objects.requireNonNull(tower, "tower must not be null");
        tower.register(this);
    }

    /**
     * Asks the control tower for landing clearance.
     */
    public void requestLanding() {
        System.out.printf("[%s] Requesting landing clearance%n", callSign);
        tower.requestLanding(this);
    }

    /**
     * Asks the control tower for take-off clearance.
     */
    public void requestTakeOff() {
        System.out.printf("[%s] Requesting take-off clearance%n", callSign);
        tower.requestTakeOff(this);
    }

    /**
     * Sends an informational broadcast via the tower.
     *
     * @param message the message to broadcast
     */
    public void broadcast(String message) {
        tower.broadcast(this, message);
    }

    /**
     * Called by the mediator to deliver a message to this aircraft.
     *
     * @param message the received message
     */
    public void receive(String message) {
        System.out.printf("[%s] Received: %s%n", callSign, message);
        receivedMessages.add(message);
    }

    /** Transitions the aircraft to airborne state (called by the mediator on take-off clearance). */
    public void takeOff() {
        this.airborne = true;
        System.out.printf("[%s] Taking off%n", callSign);
    }

    /** Transitions the aircraft to grounded state (called by the mediator on landing clearance). */
    public void land() {
        this.airborne = false;
        System.out.printf("[%s] Landing%n", callSign);
    }

    public String getCallSign() { return callSign; }
    public boolean isAirborne() { return airborne; }
    public List<String> getReceivedMessages() { return Collections.unmodifiableList(receivedMessages); }

    /** Returns a human-readable type description (e.g., "Passenger", "Cargo"). */
    public abstract String getType();
}
