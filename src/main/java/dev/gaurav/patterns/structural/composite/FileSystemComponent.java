package dev.gaurav.patterns.structural.composite;

/**
 * Component interface in the Composite pattern.
 *
 * <p><b>Pattern:</b> Composite
 *
 * <p><b>Intent:</b> Compose objects into tree structures to represent part-whole hierarchies.
 * Composite lets clients treat individual objects (leaves) and compositions (composites) uniformly.
 *
 * <p><b>Problem it solves:</b> Without this pattern, client code must distinguish between
 * files and folders using {@code instanceof} checks and explicit branching. The Composite
 * interface eliminates this: every node responds to the same messages regardless of whether
 * it is a leaf or a subtree. Operations like {@code getSize()} or {@code print()} propagate
 * through the tree recursively without the caller knowing the structure.
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>You want to represent part-whole hierarchies of objects</li>
 *   <li>You want clients to be able to ignore the difference between individual objects
 *       and compositions of objects</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Makes it harder to restrict the components of a composite — type safety requires
 *       runtime checks if only certain component types should be children</li>
 *   <li>The design can become overly general: leaf-only operations (e.g., {@code add}) on
 *       the component interface force default implementations or exceptions in leaf classes</li>
 * </ul>
 *
 * <p>Implementations: {@link File} (leaf), {@link Directory} (composite).
 */
public interface FileSystemComponent {

    /** @return the name of this file or directory */
    String getName();

    /**
     * Returns the total size of this component in bytes.
     * For a {@link File}, this is its own size. For a {@link Directory},
     * this is the recursive sum of all children's sizes.
     *
     * @return size in bytes (≥ 0)
     */
    long getSize();

    /**
     * Prints a formatted tree representation of this component and any children
     * to standard output, indented by the given prefix string.
     *
     * @param indent the indentation prefix for this level (e.g., {@code "  "}, {@code "    "})
     */
    void print(String indent);

    /** Convenience overload that prints from root with no indentation. */
    default void print() {
        print("");
    }
}
