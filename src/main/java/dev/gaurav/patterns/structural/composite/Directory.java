package dev.gaurav.patterns.structural.composite;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Composite node in the Composite pattern — represents a directory.
 *
 * <p>A {@code Directory} can hold any number of children, each of which may itself be a
 * {@link File} (leaf) or another {@code Directory} (composite). Operations like {@link #getSize()}
 * and {@link #print(String)} delegate recursively to all children, so the caller never
 * needs to know the depth or composition of the tree.
 */
public final class Directory implements FileSystemComponent {

    private final String name;
    private final List<FileSystemComponent> children = new ArrayList<>();

    /**
     * @param name the directory name (must not be null or blank)
     */
    public Directory(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("directory name must not be null or blank");
        }
        this.name = name;
    }

    /**
     * Adds a child component to this directory.
     *
     * @param component the file or subdirectory to add (must not be null)
     */
    public void add(FileSystemComponent component) {
        children.add(Objects.requireNonNull(component, "component must not be null"));
    }

    /**
     * Removes a child component from this directory.
     *
     * @param component the component to remove
     * @return {@code true} if the component was present and removed
     */
    public boolean remove(FileSystemComponent component) {
        return children.remove(component);
    }

    /** @return an unmodifiable view of the direct children of this directory */
    public List<FileSystemComponent> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * Returns the total size of this directory as the recursive sum of all children.
     * An empty directory has size 0.
     */
    @Override
    public long getSize() {
        return children.stream()
                       .mapToLong(FileSystemComponent::getSize)
                       .sum();
    }

    @Override
    public void print(String indent) {
        System.out.printf("%s📁 %s/ (%,d bytes)%n", indent, name, getSize());
        String childIndent = indent + "  ";
        for (FileSystemComponent child : children) {
            child.print(childIndent);
        }
    }

    @Override
    public String toString() {
        return "Directory{name='%s', children=%d}".formatted(name, children.size());
    }
}
