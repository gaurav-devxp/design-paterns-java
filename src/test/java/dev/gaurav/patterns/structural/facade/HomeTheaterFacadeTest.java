package dev.gaurav.patterns.structural.facade;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Facade pattern: {@link HomeTheaterFacade}.
 *
 * <p>Tests focus on the <em>observable state</em> of each subsystem after each facade operation,
 * verifying that the facade correctly orchestrates all devices without the test knowing the order.
 */
@DisplayName("Facade: HomeTheaterFacade")
class HomeTheaterFacadeTest {

    private Television tv;
    private SoundSystem soundSystem;
    private BluRayPlayer bluRay;
    private Lights lights;
    private HomeTheaterFacade facade;

    @BeforeEach
    void setUp() {
        tv = new Television();
        soundSystem = new SoundSystem();
        bluRay = new BluRayPlayer();
        lights = new Lights();
        facade = new HomeTheaterFacade(tv, soundSystem, bluRay, lights);
    }

    // -------------------------------------------------------------------------
    // watchMovie
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("watchMovie()")
    class WatchMovie {

        @Test
        @DisplayName("TV is powered on and set to HDMI 1")
        void watchMovie_turnsTvOnWithCorrectInput() {
            facade.watchMovie("Inception");

            assertAll(
                    () -> assertTrue(tv.isOn()),
                    () -> assertEquals("HDMI 1", tv.getInput())
            );
        }

        @Test
        @DisplayName("Sound system is on in SURROUND mode at volume 40")
        void watchMovie_configuresSoundSystem() {
            facade.watchMovie("Inception");

            assertAll(
                    () -> assertTrue(soundSystem.isOn()),
                    () -> assertEquals("SURROUND", soundSystem.getMode()),
                    () -> assertEquals(40, soundSystem.getVolume())
            );
        }

        @Test
        @DisplayName("Blu-ray player is on and playing the requested movie")
        void watchMovie_startsBluRayWithCorrectMovie() {
            facade.watchMovie("The Matrix");

            assertAll(
                    () -> assertTrue(bluRay.isOn()),
                    () -> assertTrue(bluRay.getCurrentMovie().isPresent()),
                    () -> assertEquals("The Matrix", bluRay.getCurrentMovie().get())
            );
        }

        @Test
        @DisplayName("Lights are dimmed to 10% for cinema ambiance")
        void watchMovie_dimmsLights() {
            facade.watchMovie("Inception");

            assertEquals(10, lights.getBrightness());
        }
    }

    // -------------------------------------------------------------------------
    // endMovie
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("endMovie()")
    class EndMovie {

        @BeforeEach
        void startMovieFirst() {
            facade.watchMovie("Inception");
        }

        @Test
        @DisplayName("TV is powered off")
        void endMovie_turnsTvOff() {
            facade.endMovie();
            assertFalse(tv.isOn());
        }

        @Test
        @DisplayName("Sound system is powered off")
        void endMovie_turnsSoundOff() {
            facade.endMovie();
            assertFalse(soundSystem.isOn());
        }

        @Test
        @DisplayName("Blu-ray is powered off and no movie is loaded")
        void endMovie_stopsBluRay() {
            facade.endMovie();

            assertAll(
                    () -> assertFalse(bluRay.isOn()),
                    () -> assertTrue(bluRay.getCurrentMovie().isEmpty())
            );
        }

        @Test
        @DisplayName("Lights return to full brightness")
        void endMovie_restoresLights() {
            facade.endMovie();
            assertEquals(100, lights.getBrightness());
        }
    }

    // -------------------------------------------------------------------------
    // listenToMusic / stopMusic
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("listenToMusic() and stopMusic()")
    class MusicMode {

        @Test
        @DisplayName("Sound system is on in STEREO mode at volume 25")
        void listenToMusic_configuresSoundForMusic() {
            facade.listenToMusic();

            assertAll(
                    () -> assertTrue(soundSystem.isOn()),
                    () -> assertEquals("STEREO", soundSystem.getMode()),
                    () -> assertEquals(25, soundSystem.getVolume())
            );
        }

        @Test
        @DisplayName("TV is off during music mode")
        void listenToMusic_turnsTvOff() {
            tv.on();  // pre-condition: TV is already on
            facade.listenToMusic();
            assertFalse(tv.isOn());
        }

        @Test
        @DisplayName("Lights are at full brightness in music mode")
        void listenToMusic_lightsAtFull() {
            lights.dim(10);
            facade.listenToMusic();
            assertEquals(100, lights.getBrightness());
        }

        @Test
        @DisplayName("stopMusic() powers off the sound system")
        void stopMusic_turnsSoundOff() {
            facade.listenToMusic();
            facade.stopMusic();
            assertFalse(soundSystem.isOn());
        }
    }

    // -------------------------------------------------------------------------
    // Construction
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Construction")
    class Construction {

        @Test
        @DisplayName("Throws NullPointerException when TV is null")
        void constructor_throwsForNullTv() {
            assertThrows(NullPointerException.class,
                    () -> new HomeTheaterFacade(null, soundSystem, bluRay, lights));
        }

        @Test
        @DisplayName("Throws NullPointerException when SoundSystem is null")
        void constructor_throwsForNullSoundSystem() {
            assertThrows(NullPointerException.class,
                    () -> new HomeTheaterFacade(tv, null, bluRay, lights));
        }

        @Test
        @DisplayName("Throws NullPointerException when BluRayPlayer is null")
        void constructor_throwsForNullBluRay() {
            assertThrows(NullPointerException.class,
                    () -> new HomeTheaterFacade(tv, soundSystem, null, lights));
        }

        @Test
        @DisplayName("Throws NullPointerException when Lights are null")
        void constructor_throwsForNullLights() {
            assertThrows(NullPointerException.class,
                    () -> new HomeTheaterFacade(tv, soundSystem, bluRay, null));
        }
    }
}
