package dev.gaurav.patterns.structural.facade;

import java.util.Objects;

/**
 * Facade — a single, simplified entry point to the home theater subsystem.
 *
 * <p><b>Pattern:</b> Facade
 *
 * <p><b>Intent:</b> Provide a unified interface to a set of interfaces in a subsystem.
 * Facade defines a higher-level interface that makes the subsystem easier to use.
 *
 * <p><b>Problem it solves:</b> A home theater system is composed of many independent
 * devices — TV, sound system, Blu-ray player, lights. Coordinating them for a simple task
 * like "watch a movie" requires six or more steps in the right order. Any client that needs
 * this must know every subsystem API. The Facade encapsulates the orchestration, exposing
 * only the verbs the user actually thinks in ({@code watchMovie}, {@code endMovie}).
 *
 * <p><b>Key distinction from Adapter:</b>
 * <ul>
 *   <li><b>Adapter</b> converts an existing interface into another — one-to-one mapping.</li>
 *   <li><b>Facade</b> provides a new, simplified interface over multiple classes — many-to-one.</li>
 * </ul>
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>You want to provide a simple interface to a complex subsystem</li>
 *   <li>You want to layer your subsystems (each layer exposes a facade to the one above)</li>
 *   <li>There are many dependencies between clients and implementation classes</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>The facade can become a "god object" if you continually add convenience methods</li>
 *   <li>Clients who need fine-grained control must bypass the facade and use the subsystem
 *       directly — the facade should not lock them out</li>
 * </ul>
 */
public class HomeTheaterFacade {

    private static final int MOVIE_VOLUME = 40;
    private static final int MUSIC_VOLUME = 25;
    private static final int MOVIE_LIGHT_LEVEL = 10;

    private final Television tv;
    private final SoundSystem soundSystem;
    private final BluRayPlayer bluRay;
    private final Lights lights;

    /**
     * @param tv          the television (must not be null)
     * @param soundSystem the surround-sound system (must not be null)
     * @param bluRay      the Blu-ray player (must not be null)
     * @param lights      the room lights (must not be null)
     */
    public HomeTheaterFacade(Television tv, SoundSystem soundSystem,
                             BluRayPlayer bluRay, Lights lights) {
        this.tv = Objects.requireNonNull(tv, "tv must not be null");
        this.soundSystem = Objects.requireNonNull(soundSystem, "soundSystem must not be null");
        this.bluRay = Objects.requireNonNull(bluRay, "bluRay must not be null");
        this.lights = Objects.requireNonNull(lights, "lights must not be null");
    }

    /**
     * Coordinates all subsystems to prepare and begin playing a movie.
     * The caller only needs to know the movie title — all device orchestration is hidden.
     *
     * @param movie the title to play
     */
    public void watchMovie(String movie) {
        System.out.println("--- Get ready to watch a movie! ---");
        lights.dim(MOVIE_LIGHT_LEVEL);
        tv.on();
        tv.setInput("HDMI 1");
        soundSystem.on();
        soundSystem.setSurroundMode("SURROUND");
        soundSystem.setVolume(MOVIE_VOLUME);
        bluRay.on();
        bluRay.play(movie);
        System.out.println("--- Enjoy " + movie + "! ---");
    }

    /**
     * Shuts down all subsystems after the movie ends.
     */
    public void endMovie() {
        System.out.println("--- Shutting down the home theater... ---");
        bluRay.stop();
        bluRay.off();
        soundSystem.off();
        tv.off();
        lights.on();
        System.out.println("--- Home theater off. ---");
    }

    /**
     * Switches the system into music mode (TV off, sound on, lights at normal).
     */
    public void listenToMusic() {
        System.out.println("--- Switching to music mode ---");
        bluRay.off();
        tv.off();
        soundSystem.on();
        soundSystem.setSurroundMode("STEREO");
        soundSystem.setVolume(MUSIC_VOLUME);
        lights.on();
        System.out.println("--- Music mode ready ---");
    }

    /**
     * Stops music playback and powers down the sound system.
     */
    public void stopMusic() {
        System.out.println("--- Stopping music ---");
        soundSystem.off();
        System.out.println("--- Music stopped ---");
    }

    // Expose subsystems for testing — allows callers to inspect state without bypassing facade
    public Television getTv() { return tv; }
    public SoundSystem getSoundSystem() { return soundSystem; }
    public BluRayPlayer getBluRay() { return bluRay; }
    public Lights getLights() { return lights; }
}
