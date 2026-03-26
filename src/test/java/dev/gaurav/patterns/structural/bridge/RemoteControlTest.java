package dev.gaurav.patterns.structural.bridge;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit and integration tests for the Bridge pattern: {@link RemoteControl} / {@link AdvancedRemote}.
 */
@DisplayName("Bridge: RemoteControl + Device")
class RemoteControlTest {

    // -------------------------------------------------------------------------
    // Basic remote with TV
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("RemoteControl with Tv")
    class BasicRemoteWithTv {

        @Test
        @DisplayName("togglePower() turns an OFF device ON")
        void togglePower_turnsOnDeviceThatIsOff() {
            Tv tv = new Tv();
            RemoteControl remote = new RemoteControl(tv);

            assertFalse(tv.isEnabled());
            remote.togglePower();
            assertTrue(tv.isEnabled());
        }

        @Test
        @DisplayName("togglePower() turns an ON device OFF")
        void togglePower_turnsOffDeviceThatIsOn() {
            Tv tv = new Tv();
            RemoteControl remote = new RemoteControl(tv);
            tv.enable();

            remote.togglePower();

            assertFalse(tv.isEnabled());
        }

        @Test
        @DisplayName("volumeUp() increases volume by 10")
        void volumeUp_increasesVolumeByTen() {
            Tv tv = new Tv();                       // default volume = 30
            RemoteControl remote = new RemoteControl(tv);

            remote.volumeUp();

            assertEquals(40, tv.getVolume());
        }

        @Test
        @DisplayName("volumeDown() decreases volume by 10")
        void volumeDown_decreasesVolumeByTen() {
            Tv tv = new Tv();
            RemoteControl remote = new RemoteControl(tv);

            remote.volumeDown();

            assertEquals(20, tv.getVolume());
        }

        @Test
        @DisplayName("volume is clamped to 0 when going below minimum")
        void volumeDown_clampedToZero() {
            Tv tv = new Tv();
            tv.setVolume(5);
            RemoteControl remote = new RemoteControl(tv);

            remote.volumeDown();   // 5 - 10 = -5 → clamped to 0

            assertEquals(0, tv.getVolume());
        }

        @Test
        @DisplayName("volume is clamped to 100 when going above maximum")
        void volumeUp_clampedToHundred() {
            Tv tv = new Tv();
            tv.setVolume(95);
            RemoteControl remote = new RemoteControl(tv);

            remote.volumeUp();   // 95 + 10 = 105 → clamped to 100

            assertEquals(100, tv.getVolume());
        }

        @Test
        @DisplayName("channelUp() increments the channel by 1")
        void channelUp_incrementsChannel() {
            Tv tv = new Tv();                       // default channel = 1
            RemoteControl remote = new RemoteControl(tv);

            remote.channelUp();

            assertEquals(2, tv.getChannel());
        }

        @Test
        @DisplayName("channelDown() decrements the channel")
        void channelDown_decrementsChannel() {
            Tv tv = new Tv();
            tv.setChannel(5);
            RemoteControl remote = new RemoteControl(tv);

            remote.channelDown();

            assertEquals(4, tv.getChannel());
        }

        @Test
        @DisplayName("channelDown() does not go below channel 1")
        void channelDown_doesNotGoBelowOne() {
            Tv tv = new Tv();                       // default channel = 1
            RemoteControl remote = new RemoteControl(tv);

            remote.channelDown();

            assertEquals(1, tv.getChannel());
        }
    }

    // -------------------------------------------------------------------------
    // Basic remote with Radio — same abstraction, different implementor
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("RemoteControl with Radio (same abstraction, different device)")
    class BasicRemoteWithRadio {

        @Test
        @DisplayName("togglePower() works identically for Radio")
        void togglePower_worksWithRadio() {
            Radio radio = new Radio();
            RemoteControl remote = new RemoteControl(radio);

            remote.togglePower();

            assertTrue(radio.isEnabled());
        }

        @Test
        @DisplayName("volumeUp() works on Radio")
        void volumeUp_worksWithRadio() {
            Radio radio = new Radio();              // default volume = 20
            RemoteControl remote = new RemoteControl(radio);

            remote.volumeUp();

            assertEquals(30, radio.getVolume());
        }
    }

    // -------------------------------------------------------------------------
    // Advanced remote
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("AdvancedRemote")
    class AdvancedRemoteTests {

        @Test
        @DisplayName("mute() sets volume to 0")
        void mute_setsVolumeToZero() {
            Tv tv = new Tv();
            tv.setVolume(50);
            AdvancedRemote remote = new AdvancedRemote(tv);

            remote.mute();

            assertAll(
                    () -> assertEquals(0, tv.getVolume()),
                    () -> assertTrue(remote.isMuted())
            );
        }

        @Test
        @DisplayName("mute() called twice restores original volume")
        void mute_calledTwice_restoresVolume() {
            Tv tv = new Tv();
            tv.setVolume(60);
            AdvancedRemote remote = new AdvancedRemote(tv);

            remote.mute();
            remote.mute();  // unmute

            assertAll(
                    () -> assertEquals(60, tv.getVolume()),
                    () -> assertFalse(remote.isMuted())
            );
        }

        @Test
        @DisplayName("setChannel() tunes directly to the specified channel")
        void setChannel_tunesDirectly() {
            Tv tv = new Tv();
            AdvancedRemote remote = new AdvancedRemote(tv);

            remote.setChannel(42);

            assertEquals(42, tv.getChannel());
        }

        @Test
        @DisplayName("AdvancedRemote inherits all basic remote behaviour")
        void advancedRemote_inheritsBasicBehaviour() {
            Radio radio = new Radio();
            AdvancedRemote remote = new AdvancedRemote(radio);

            remote.togglePower();
            remote.volumeUp();

            assertAll(
                    () -> assertTrue(radio.isEnabled()),
                    () -> assertEquals(30, radio.getVolume())
            );
        }
    }

    // -------------------------------------------------------------------------
    // Construction
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("Throws NullPointerException when device is null")
    void constructor_throwsForNullDevice() {
        assertThrows(NullPointerException.class, () -> new RemoteControl(null));
    }
}
