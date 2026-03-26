package dev.gaurav.patterns.structural.proxy;

import java.util.Objects;

/**
 * Virtual Proxy — defers creation of the expensive {@link HighResolutionImage} until first use.
 *
 * <p>The proxy holds only the image metadata (file path, dimensions). The real
 * {@link HighResolutionImage} (which triggers disk I/O in its constructor) is not created
 * until {@link #display()} is called for the first time. Subsequent calls reuse the already-loaded
 * instance. The client code is completely unaware of this deferral — it simply calls methods on
 * an {@link ImageLoader}.
 *
 * <p>Additionally, this proxy demonstrates a <b>logging/monitoring</b> concern: it records
 * how many times the image has been displayed, a cross-cutting concern that would otherwise
 * require modifying the real subject.
 */
public final class LazyImageProxy implements ImageLoader {

    private final String filePath;
    private final int width;
    private final int height;

    private HighResolutionImage realImage;   // null until display() is called
    private int displayCount = 0;

    /**
     * Creates a proxy without loading the real image.
     * No disk I/O occurs at this point.
     *
     * @param filePath the image file path (must not be null or blank)
     * @param width    image width in pixels (must be positive)
     * @param height   image height in pixels (must be positive)
     */
    public LazyImageProxy(String filePath, int width, int height) {
        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("filePath must not be null or blank");
        }
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("width and height must be positive");
        }
        this.filePath = filePath;
        this.width = width;
        this.height = height;
    }

    /**
     * Lazily initialises the real image on the first call, then delegates.
     * Subsequent calls skip initialisation and delegate directly.
     */
    @Override
    public void display() {
        if (realImage == null) {
            System.out.printf("[LazyImageProxy] First access — loading '%s'%n", filePath);
            realImage = new HighResolutionImage(filePath, width, height);
        }
        displayCount++;
        System.out.printf("[LazyImageProxy] Display #%d for '%s'%n", displayCount, filePath);
        realImage.display();
    }

    /** @return {@code true} only after {@link #display()} has been called at least once */
    @Override
    public boolean isLoaded() {
        return realImage != null && realImage.isLoaded();
    }

    @Override
    public String getFilePath() { return filePath; }

    @Override
    public int getWidth() { return width; }

    @Override
    public int getHeight() { return height; }

    /**
     * Returns the number of times {@link #display()} has been called on this proxy.
     *
     * @return display invocation count (≥ 0)
     */
    public int getDisplayCount() { return displayCount; }
}
