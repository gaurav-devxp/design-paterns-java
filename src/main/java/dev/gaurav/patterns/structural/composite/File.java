package dev.gaurav.patterns.structural.composite;

import java.util.Objects;

/**
 * Leaf node in the Composite pattern — represents a single file.
 *
 * <p>A {@code File} has no children. It is the terminal element of the tree.
 * Its {@link #getSize()} returns its own byte count directly (no delegation needed).
 */
public final class File implements FileSystemComponent {

    private final String name;
    private final long sizeInBytes;

    /**
     * @param name        the file name (must not be null or blank)
     * @param sizeInBytes the file size in bytes (must be ≥ 0)
     * @throws IllegalArgumentException if name is blank or sizeInBytes is negative
     */
    public File(String name, long sizeInBytes) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("file name must not be null or blank");
        }
        if (sizeInBytes < 0) {
            throw new IllegalArgumentException("sizeInBytes must not be negative");
        }
        this.name = name;
        this.sizeInBytes = sizeInBytes;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSize() {
        return sizeInBytes;
    }

    @Override
    public void print(String indent) {
        System.out.printf("%s📄 %s (%,d bytes)%n", indent, name, sizeInBytes);
    }

    @Override
    public String toString() {
        return "File{name='%s', size=%d}".formatted(name, sizeInBytes);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof File file)) return false;
        return sizeInBytes == file.sizeInBytes && Objects.equals(name, file.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, sizeInBytes);
    }
}
