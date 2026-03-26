package dev.gaurav.patterns.behavioral.mediator;

/**
 * Mediator interface in the Mediator pattern.
 *
 * <p><b>Pattern:</b> Mediator
 *
 * <p><b>Intent:</b> Define an object that encapsulates how a set of objects interact.
 * Mediator promotes loose coupling by keeping objects from referring to each other explicitly,
 * and it lets you vary their interaction independently.
 *
 * <p><b>Problem it solves:</b> In an air traffic control system, aircraft need to coordinate
 * landings and take-offs. If each aircraft communicated directly with every other aircraft
 * there would be O(n²) communication links; adding a new aircraft type would require updating
 * all existing aircraft. The {@link ControlTower} mediator centralises all communication:
 * each aircraft only talks to the tower, and the tower decides who else needs to know.
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>A set of objects communicate in well-defined but complex ways, and the resulting
 *       interdependencies are hard to understand</li>
 *   <li>Reusing an object is difficult because it refers to and communicates with many others</li>
 *   <li>Behaviour that is distributed between several classes should be customisable
 *       without a lot of subclassing</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>The mediator itself can become a "god object" if the interaction logic grows complex</li>
 *   <li>Centralised control can become a single point of failure</li>
 * </ul>
 *
 * <p>Concrete mediators: {@link ControlTower}.
 * Colleagues: {@link Aircraft} (abstract), {@link PassengerAircraft}, {@link CargoAircraft}.
 */
public interface AirTrafficControl {

    /**
     * Called by an aircraft requesting permission to land.
     *
     * @param aircraft the aircraft making the request
     */
    void requestLanding(Aircraft aircraft);

    /**
     * Called by an aircraft requesting permission to take off.
     *
     * @param aircraft the aircraft making the request
     */
    void requestTakeOff(Aircraft aircraft);

    /**
     * Sends an informational message from one aircraft to all others via the tower.
     *
     * @param from    the sending aircraft
     * @param message the message content
     */
    void broadcast(Aircraft from, String message);

    /**
     * Registers an aircraft with this control tower.
     *
     * @param aircraft the aircraft to register
     */
    void register(Aircraft aircraft);
}
