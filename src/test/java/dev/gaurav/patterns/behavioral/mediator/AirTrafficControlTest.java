package dev.gaurav.patterns.behavioral.mediator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit and integration tests for the Mediator pattern: {@link ControlTower}.
 */
@DisplayName("Mediator: Air Traffic Control Tower")
class AirTrafficControlTest {

    private ControlTower tower;
    private PassengerAircraft flight1;
    private PassengerAircraft flight2;
    private CargoAircraft cargo1;

    @BeforeEach
    void setUp() {
        tower = new ControlTower("Heathrow");
        flight1 = new PassengerAircraft("BA-247", tower);
        flight2 = new PassengerAircraft("LH-440", tower);
        cargo1  = new CargoAircraft("FX-881", tower);
    }

    // -------------------------------------------------------------------------
    // Registration
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Aircraft registration")
    class Registration {

        @Test
        @DisplayName("All aircraft are registered with the tower upon construction")
        void allAircraft_registeredOnConstruction() {
            assertEquals(3, tower.getRegisteredAircraft().size());
        }

        @Test
        @DisplayName("Registered aircraft list contains all three aircraft")
        void registeredList_containsAllAircraft() {
            var registered = tower.getRegisteredAircraft();
            assertAll(
                    () -> assertTrue(registered.contains(flight1)),
                    () -> assertTrue(registered.contains(flight2)),
                    () -> assertTrue(registered.contains(cargo1))
            );
        }
    }

    // -------------------------------------------------------------------------
    // Landing
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Landing requests")
    class LandingRequests {

        @Test
        @DisplayName("requestLanding() transitions aircraft to grounded state")
        void landing_transitionsAircraftToGrounded() {
            flight1.requestLanding();
            assertFalse(flight1.isAirborne());
        }

        @Test
        @DisplayName("Landing aircraft receives 'Cleared to land' message")
        void landing_aircraftReceivesClearance() {
            flight1.requestLanding();
            assertTrue(flight1.getReceivedMessages().stream()
                    .anyMatch(m -> m.contains("Cleared to land")));
        }

        @Test
        @DisplayName("Other aircraft are notified when an aircraft lands")
        void landing_otherAircraftAreNotified() {
            flight1.requestLanding();

            assertAll(
                    () -> assertTrue(flight2.getReceivedMessages().stream()
                            .anyMatch(m -> m.contains("BA-247"))),
                    () -> assertTrue(cargo1.getReceivedMessages().stream()
                            .anyMatch(m -> m.contains("BA-247")))
            );
        }

        @Test
        @DisplayName("Landing aircraft is NOT notified about itself")
        void landing_aircraftNotNotifiedAboutItself() {
            flight1.requestLanding();
            long ownMessages = flight1.getReceivedMessages().stream()
                    .filter(m -> m.contains("Runway 1 occupied by BA-247"))
                    .count();
            assertEquals(0, ownMessages,
                    "The landing aircraft must not receive its own runway notification");
        }
    }

    // -------------------------------------------------------------------------
    // Take-off
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Take-off requests")
    class TakeOffRequests {

        @Test
        @DisplayName("requestTakeOff() transitions aircraft to airborne state")
        void takeOff_transitionsAircraftToAirborne() {
            flight1.requestTakeOff();
            assertTrue(flight1.isAirborne());
        }

        @Test
        @DisplayName("Other aircraft are notified when an aircraft departs")
        void takeOff_otherAircraftAreNotified() {
            flight1.requestTakeOff();

            assertTrue(flight2.getReceivedMessages().stream()
                    .anyMatch(m -> m.contains("BA-247")));
        }
    }

    // -------------------------------------------------------------------------
    // Broadcast
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Broadcasts via tower")
    class Broadcasts {

        @Test
        @DisplayName("Broadcast message reaches all other registered aircraft")
        void broadcast_reachesAllOtherAircraft() {
            flight1.broadcast("Turbulence at FL350");

            assertAll(
                    () -> assertTrue(flight2.getReceivedMessages().stream()
                            .anyMatch(m -> m.contains("Turbulence at FL350"))),
                    () -> assertTrue(cargo1.getReceivedMessages().stream()
                            .anyMatch(m -> m.contains("Turbulence at FL350")))
            );
        }

        @Test
        @DisplayName("Sender does NOT receive its own broadcast")
        void broadcast_senderDoesNotReceiveOwnMessage() {
            flight1.broadcast("Test message");
            assertFalse(flight1.getReceivedMessages().stream()
                    .anyMatch(m -> m.contains("Test message")));
        }
    }

    // -------------------------------------------------------------------------
    // Tower event log
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("Tower records all events in its log")
    void tower_recordsAllEventsInLog() {
        flight1.requestTakeOff();
        flight2.requestLanding();

        assertAll(
                () -> assertFalse(tower.getEventLog().isEmpty()),
                () -> assertTrue(tower.getEventLog().stream().anyMatch(e -> e.contains("BA-247"))),
                () -> assertTrue(tower.getEventLog().stream().anyMatch(e -> e.contains("LH-440")))
        );
    }

    // -------------------------------------------------------------------------
    // Decoupling — aircraft do not reference each other directly
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("Aircraft communicate only through the tower — no direct references")
    void aircraft_doNotHoldDirectReferences() {
        // This is verified structurally: Aircraft has no fields of type Aircraft.
        // Here we verify behavior: flight2 receives flight1's info only via the tower.
        flight1.requestTakeOff();
        assertTrue(flight2.getReceivedMessages().stream()
                .anyMatch(m -> m.contains("BA-247")),
                "flight2 must be informed of flight1's departure via the tower");
    }
}
