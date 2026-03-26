package dev.gaurav.patterns.behavioral.mediator;

/** Concrete Colleague — a cargo freight aircraft. */
public final class CargoAircraft extends Aircraft {

    public CargoAircraft(String callSign, AirTrafficControl tower) {
        super(callSign, tower);
    }

    @Override
    public String getType() {
        return "Cargo";
    }
}
