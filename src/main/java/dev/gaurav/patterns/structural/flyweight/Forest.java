package dev.gaurav.patterns.structural.flyweight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Client — builds and renders a forest using the Flyweight pattern.
 *
 * <p>The {@code Forest} delegates tree-type creation to a {@link TreeTypeFactory}, ensuring
 * that repeated requests for the same species/colour/texture combination reuse a single
 * shared {@link TreeType} rather than allocating a new one.
 */
public final class Forest {

    private final List<Tree> trees = new ArrayList<>();
    private final TreeTypeFactory factory;

    /**
     * @param factory the flyweight factory used to obtain shared tree types (must not be null)
     */
    public Forest(TreeTypeFactory factory) {
        this.factory = Objects.requireNonNull(factory, "factory must not be null");
    }

    /**
     * Plants a tree at the given position. If a {@link TreeType} matching the given
     * intrinsic state already exists in the factory pool it will be reused.
     *
     * @param x       horizontal position
     * @param y       vertical position
     * @param name    species name
     * @param color   foliage colour
     * @param texture texture identifier
     */
    public void plantTree(int x, int y, String name, String color, String texture) {
        TreeType type = factory.getTreeType(name, color, texture);
        trees.add(new Tree(x, y, type));
    }

    /**
     * Draws every tree in the forest by invoking {@link Tree#draw()} for each.
     */
    public void draw() {
        for (Tree tree : trees) {
            tree.draw();
        }
    }

    /** @return the total number of tree instances in this forest */
    public int treeCount() {
        return trees.size();
    }

    /** @return an unmodifiable view of all trees */
    public List<Tree> getTrees() {
        return Collections.unmodifiableList(trees);
    }
}
