package dev.gaurav.patterns.behavioral.mediator;

/** Concrete Colleague — a commercial passenger aircraft. */
public final class PassengerAircraft extends Aircraft {

    public PassengerAircraft(String callSign, AirTrafficControl tower) {
        super(callSign, tower);
    }

    @Override
    public String getType() {
        return "Passenger";
    }
}
