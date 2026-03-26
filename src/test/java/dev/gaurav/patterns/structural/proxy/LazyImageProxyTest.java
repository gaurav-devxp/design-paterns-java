package dev.gaurav.patterns.structural.proxy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit and integration tests for the Proxy pattern: {@link LazyImageProxy}.
 */
@DisplayName("Proxy: LazyImageProxy (Virtual Proxy)")
class LazyImageProxyTest {

    // -------------------------------------------------------------------------
    // Lazy initialisation
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Lazy initialisation")
    class LazyInit {

        @Test
        @DisplayName("Image is NOT loaded immediately after proxy construction")
        void proxy_doesNotLoadImageOnConstruction() {
            ImageLoader proxy = new LazyImageProxy("photo.jpg", 1920, 1080);

            assertFalse(proxy.isLoaded(),
                    "Real image must not be loaded until display() is called");
        }

        @Test
        @DisplayName("Image IS loaded after the first call to display()")
        void proxy_loadsImageOnFirstDisplay() {
            ImageLoader proxy = new LazyImageProxy("photo.jpg", 1920, 1080);

            proxy.display();

            assertTrue(proxy.isLoaded(), "Real image must be loaded after display()");
        }

        @Test
        @DisplayName("Image remains loaded on subsequent display() calls (no reload)")
        void proxy_doesNotReloadOnSubsequentDisplayCalls() {
            LazyImageProxy proxy = new LazyImageProxy("photo.jpg", 1920, 1080);

            proxy.display();
            proxy.display();
            proxy.display();

            // Still loaded, and display count reflects all 3 calls
            assertAll(
                    () -> assertTrue(proxy.isLoaded()),
                    () -> assertEquals(3, proxy.getDisplayCount())
            );
        }
    }

    // -------------------------------------------------------------------------
    // Metadata delegation
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Metadata delegation (available without loading)")
    class MetadataDelegation {

        @Test
        @DisplayName("getFilePath() returns the path without triggering a load")
        void getFilePath_doesNotTriggerLoad() {
            LazyImageProxy proxy = new LazyImageProxy("landscape.png", 3840, 2160);

            assertEquals("landscape.png", proxy.getFilePath());
            assertFalse(proxy.isLoaded(), "Accessing metadata must not load the real image");
        }

        @Test
        @DisplayName("getWidth() and getHeight() return correct values without loading")
        void getDimensions_returnCorrectValuesWithoutLoad() {
            ImageLoader proxy = new LazyImageProxy("portrait.jpg", 1080, 1920);

            assertAll(
                    () -> assertEquals(1080, proxy.getWidth()),
                    () -> assertEquals(1920, proxy.getHeight()),
                    () -> assertFalse(proxy.isLoaded())
            );
        }
    }

    // -------------------------------------------------------------------------
    // Display counter
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Display count tracking")
    class DisplayCount {

        @Test
        @DisplayName("displayCount starts at 0 before any display() call")
        void displayCount_startsAtZero() {
            LazyImageProxy proxy = new LazyImageProxy("img.jpg", 800, 600);
            assertEquals(0, proxy.getDisplayCount());
        }

        @Test
        @DisplayName("displayCount increments with every display() call")
        void displayCount_incrementsOnEachCall() {
            LazyImageProxy proxy = new LazyImageProxy("img.jpg", 800, 600);

            proxy.display();
            proxy.display();
            proxy.display();

            assertEquals(3, proxy.getDisplayCount());
        }
    }

    // -------------------------------------------------------------------------
    // Proxy transparency
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Proxy transparency — client sees ImageLoader, not LazyImageProxy")
    class ProxyTransparency {

        @Test
        @DisplayName("Proxy is assignable to ImageLoader — transparent substitution")
        void proxy_implementsImageLoaderInterface() {
            ImageLoader loader = new LazyImageProxy("hero.png", 400, 300);
            assertInstanceOf(ImageLoader.class, loader);
        }

        @Test
        @DisplayName("Client using ImageLoader interface is unaware of lazy loading")
        void client_usingInterface_unaware_ofLazyLoading() {
            // Client code only knows ImageLoader
            ImageLoader loader = new LazyImageProxy("bg.jpg", 1280, 720);

            assertFalse(loader.isLoaded());
            loader.display();               // first call triggers load transparently
            assertTrue(loader.isLoaded());
        }
    }

    // -------------------------------------------------------------------------
    // Guard clauses
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Construction guard clauses")
    class GuardClauses {

        @Test
        @DisplayName("Throws IllegalArgumentException for null file path")
        void constructor_throwsForNullFilePath() {
            assertThrows(IllegalArgumentException.class,
                    () -> new LazyImageProxy(null, 800, 600));
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for blank file path")
        void constructor_throwsForBlankFilePath() {
            assertThrows(IllegalArgumentException.class,
                    () -> new LazyImageProxy("  ", 800, 600));
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for zero width")
        void constructor_throwsForZeroWidth() {
            assertThrows(IllegalArgumentException.class,
                    () -> new LazyImageProxy("img.jpg", 0, 600));
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for negative height")
        void constructor_throwsForNegativeHeight() {
            assertThrows(IllegalArgumentException.class,
                    () -> new LazyImageProxy("img.jpg", 800, -1));
        }
    }
}
