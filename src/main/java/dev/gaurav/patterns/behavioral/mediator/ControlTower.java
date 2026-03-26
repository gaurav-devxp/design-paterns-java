package dev.gaurav.patterns.behavioral.mediator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Concrete Mediator — the control tower that coordinates all aircraft.
 *
 * <p>Every coordination decision lives here. Aircraft simply state their intent
 * (request landing / take-off / broadcast) and the tower handles the rest.
 * Adding a new aircraft type or a new coordination rule requires no changes to
 * existing aircraft classes — only the tower changes.
 */
public final class ControlTower implements AirTrafficControl {

    private final String name;
    private final List<Aircraft> registered = new ArrayList<>();
    private final List<String> eventLog = new ArrayList<>();

    public ControlTower(String name) {
        this.name = Objects.requireNonNull(name, "name must not be null");
    }

    @Override
    public void register(Aircraft aircraft) {
        registered.add(Objects.requireNonNull(aircraft, "aircraft must not be null"));
        log("Registered %s aircraft %s".formatted(aircraft.getType(), aircraft.getCallSign()));
    }

    @Override
    public void requestLanding(Aircraft aircraft) {
        String message = "[%s] %s cleared to land on runway 1".formatted(name, aircraft.getCallSign());
        log(message);
        aircraft.receive("Cleared to land");
        aircraft.land();
        // Notify all other airborne aircraft of runway status
        broadcastExcept(aircraft, "Runway 1 occupied by " + aircraft.getCallSign());
    }

    @Override
    public void requestTakeOff(Aircraft aircraft) {
        String message = "[%s] %s cleared for take-off".formatted(name, aircraft.getCallSign());
        log(message);
        aircraft.receive("Cleared for take-off");
        aircraft.takeOff();
        broadcastExcept(aircraft, aircraft.getCallSign() + " has departed");
    }

    @Override
    public void broadcast(Aircraft from, String message) {
        String formatted = "[%s via Tower] %s".formatted(from.getCallSign(), message);
        log(formatted);
        broadcastExcept(from, formatted);
    }

    /** @return an unmodifiable view of all registered aircraft */
    public List<Aircraft> getRegisteredAircraft() {
        return Collections.unmodifiableList(registered);
    }

    /** @return an unmodifiable view of all events logged by the tower */
    public List<String> getEventLog() {
        return Collections.unmodifiableList(eventLog);
    }

    private void broadcastExcept(Aircraft sender, String message) {
        for (Aircraft a : registered) {
            if (a != sender) {
                a.receive(message);
            }
        }
    }

    private void log(String event) {
        System.out.printf("[Tower:%s] %s%n", name, event);
        eventLog.add(event);
    }
}
