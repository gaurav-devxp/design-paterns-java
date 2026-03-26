package dev.gaurav.patterns.structural.proxy;

import java.util.Objects;

/**
 * Real Subject — a high-resolution image loaded eagerly from disk.
 *
 * <p>The constructor simulates an expensive I/O operation (reading a large image file).
 * In production this might involve JPEG decoding, colour-space conversion, and allocation
 * of a large pixel buffer.
 */
public final class HighResolutionImage implements ImageLoader {

    private final String filePath;
    private final int width;
    private final int height;
    private boolean loaded = false;

    /**
     * Loads the image from disk immediately.
     *
     * @param filePath the path to the image file (must not be null or blank)
     * @param width    image width in pixels (must be positive)
     * @param height   image height in pixels (must be positive)
     */
    public HighResolutionImage(String filePath, int width, int height) {
        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("filePath must not be null or blank");
        }
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("width and height must be positive");
        }
        this.filePath = filePath;
        this.width = width;
        this.height = height;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.printf("[HighResolutionImage] Loading '%s' (%dx%d) from disk...%n",
                filePath, width, height);
        // Simulate expensive I/O
        this.loaded = true;
        System.out.printf("[HighResolutionImage] Loaded '%s'%n", filePath);
    }

    @Override
    public void display() {
        System.out.printf("[HighResolutionImage] Displaying '%s' (%dx%d)%n",
                filePath, width, height);
    }

    @Override
    public String getFilePath() { return filePath; }

    @Override
    public int getWidth() { return width; }

    @Override
    public int getHeight() { return height; }

    @Override
    public boolean isLoaded() { return loaded; }
}
