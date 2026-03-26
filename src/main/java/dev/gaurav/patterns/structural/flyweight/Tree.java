package dev.gaurav.patterns.structural.flyweight;

import java.util.Objects;

/**
 * Context — stores the <em>extrinsic</em> (unique-per-instance) state of a single tree.
 *
 * <p>Each {@code Tree} object is lightweight: it contains only an x/y position and a
 * reference to its shared {@link TreeType} flyweight. The heavy intrinsic data (colour,
 * texture) is never duplicated; it lives in the shared {@link TreeType}.
 */
public final class Tree {

    private final int x;
    private final int y;
    private final TreeType type;

    /**
     * @param x    horizontal canvas position
     * @param y    vertical canvas position
     * @param type the shared tree type (must not be null)
     */
    public Tree(int x, int y, TreeType type) {
        this.x = x;
        this.y = y;
        this.type = Objects.requireNonNull(type, "treeType must not be null");
    }

    /**
     * Renders this tree by delegating to the flyweight, passing extrinsic position as arguments.
     */
    public void draw() {
        type.draw(x, y);
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public TreeType getType() { return type; }

    @Override
    public String toString() {
        return "Tree{x=%d, y=%d, type=%s}".formatted(x, y, type.getName());
    }
}
