package dev.gaurav.patterns.structural.flyweight;

import java.util.Objects;

/**
 * Flyweight — stores the <em>intrinsic</em> (shared, context-independent) state of a tree type.
 *
 * <p><b>Pattern:</b> Flyweight
 *
 * <p><b>Intent:</b> Use sharing to efficiently support a large number of fine-grained objects.
 * The pattern separates object state into two parts:
 * <ul>
 *   <li><b>Intrinsic state</b> — stored inside the flyweight, shared across all instances of
 *       the same type. Immutable. Example: a tree's species name, colour, and texture data.</li>
 *   <li><b>Extrinsic state</b> — computed or passed in by the client for each individual usage.
 *       Example: a specific tree's x/y position in the forest.</li>
 * </ul>
 *
 * <p><b>Problem it solves:</b> Rendering a forest with 1,000,000 trees, each with colour and
 * texture data (say 1 KB per object), would require ~1 GB of RAM. With Flyweight, all oaks
 * share <em>one</em> {@code TreeType} object; each {@link Tree} only stores its coordinates
 * and a reference to its shared {@code TreeType}. RAM usage drops from O(N × data) to
 * O(types × data + N × coordinates).
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>An application uses a huge number of objects whose sheer number would consume too much RAM</li>
 *   <li>Most object state can be made extrinsic (passed in at use time)</li>
 *   <li>Many groups of objects may be replaced by a few shared objects once extrinsic state is removed</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Trades RAM for CPU — every call passes extrinsic state explicitly</li>
 *   <li>Adds complexity: developers must distinguish intrinsic vs. extrinsic state carefully</li>
 *   <li>Flyweights must be immutable; any attempt to mutate shared state causes bugs for all users</li>
 * </ul>
 */
public final class TreeType {

    private final String name;
    private final String color;
    private final String texture;

    /**
     * @param name    the species name (e.g., "Oak", "Pine")
     * @param color   the foliage colour descriptor (e.g., "dark green")
     * @param texture a texture identifier or resource path used by the renderer
     */
    TreeType(String name, String color, String texture) {
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.color = Objects.requireNonNull(color, "color must not be null");
        this.texture = Objects.requireNonNull(texture, "texture must not be null");
    }

    /**
     * Draws this tree type at the given coordinates using the extrinsic position state
     * supplied by the caller. The flyweight itself never stores position.
     *
     * @param x the horizontal canvas coordinate
     * @param y the vertical canvas coordinate
     */
    public void draw(int x, int y) {
        System.out.printf("[Renderer] Drawing %s (color=%s, texture=%s) at (%d, %d)%n",
                name, color, texture, x, y);
    }

    public String getName() { return name; }
    public String getColor() { return color; }
    public String getTexture() { return texture; }

    @Override
    public String toString() {
        return "TreeType{name='%s', color='%s', texture='%s'}".formatted(name, color, texture);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TreeType t)) return false;
        return Objects.equals(name, t.name)
                && Objects.equals(color, t.color)
                && Objects.equals(texture, t.texture);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, color, texture);
    }
}
