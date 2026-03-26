package dev.gaurav.patterns.structural.composite;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit and integration tests for the Composite pattern: {@link Directory} and {@link File}.
 */
@DisplayName("Composite: FileSystem (File + Directory)")
class FileSystemCompositeTest {

    // -------------------------------------------------------------------------
    // File (leaf)
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("File (leaf)")
    class FileTests {

        @Test
        @DisplayName("getName() returns the name provided at construction")
        void getName_returnsConstructorName() {
            File file = new File("readme.txt", 1024);
            assertEquals("readme.txt", file.getName());
        }

        @Test
        @DisplayName("getSize() returns the exact byte count")
        void getSize_returnsExactSize() {
            File file = new File("image.png", 204_800);
            assertEquals(204_800, file.getSize());
        }

        @Test
        @DisplayName("Zero-size file is valid")
        void file_withZeroSize_isValid() {
            File empty = new File("empty.txt", 0);
            assertEquals(0, empty.getSize());
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for blank name")
        void file_throwsForBlankName() {
            assertThrows(IllegalArgumentException.class, () -> new File("  ", 100));
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for negative size")
        void file_throwsForNegativeSize() {
            assertThrows(IllegalArgumentException.class, () -> new File("bad.txt", -1));
        }
    }

    // -------------------------------------------------------------------------
    // Directory (composite)
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Directory (composite)")
    class DirectoryTests {

        @Test
        @DisplayName("Empty directory has size 0")
        void emptyDirectory_hasZeroSize() {
            Directory dir = new Directory("empty");
            assertEquals(0, dir.getSize());
        }

        @Test
        @DisplayName("Directory size equals sum of direct file children")
        void directory_sizeIsSumOfChildren() {
            Directory dir = new Directory("docs");
            dir.add(new File("a.txt", 100));
            dir.add(new File("b.txt", 200));

            assertEquals(300, dir.getSize());
        }

        @Test
        @DisplayName("Nested directories accumulate size recursively")
        void directory_sizeIsRecursive() {
            Directory root = new Directory("root");
            Directory sub = new Directory("sub");
            sub.add(new File("deep.txt", 500));
            root.add(new File("top.txt", 100));
            root.add(sub);

            assertEquals(600, root.getSize());
        }

        @Test
        @DisplayName("getChildren() returns an unmodifiable view")
        void getChildren_isUnmodifiable() {
            Directory dir = new Directory("locked");
            dir.add(new File("f.txt", 1));

            assertThrows(UnsupportedOperationException.class,
                    () -> dir.getChildren().add(new File("extra.txt", 1)));
        }

        @Test
        @DisplayName("remove() reduces size accordingly")
        void remove_updatesSizeCorrectly() {
            Directory dir = new Directory("src");
            File file = new File("Main.java", 2048);
            dir.add(file);

            assertEquals(2048, dir.getSize());
            dir.remove(file);
            assertEquals(0, dir.getSize());
        }

        @Test
        @DisplayName("remove() returns false when component is not present")
        void remove_returnsFalseWhenNotPresent() {
            Directory dir = new Directory("src");
            assertFalse(dir.remove(new File("ghost.txt", 10)));
        }

        @Test
        @DisplayName("add() throws NullPointerException for null component")
        void add_throwsForNull() {
            Directory dir = new Directory("d");
            assertThrows(NullPointerException.class, () -> dir.add(null));
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for blank directory name")
        void directory_throwsForBlankName() {
            assertThrows(IllegalArgumentException.class, () -> new Directory(""));
        }
    }

    // -------------------------------------------------------------------------
    // Integration — uniform treatment of leaves and composites
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Integration — uniform client treatment")
    class Integration {

        @Test
        @DisplayName("Client can call getSize() on any FileSystemComponent uniformly")
        void uniformInterface_workForBothLeafAndComposite() {
            // Arrange
            Directory root = new Directory("project");
            Directory src = new Directory("src");
            src.add(new File("Main.java", 4_096));
            src.add(new File("App.java", 2_048));

            Directory resources = new Directory("resources");
            resources.add(new File("config.yaml", 512));

            root.add(src);
            root.add(resources);
            root.add(new File("pom.xml", 1_024));

            // Client treats root as FileSystemComponent — no instanceof checks
            FileSystemComponent component = root;

            assertAll(
                    () -> assertEquals("project", component.getName()),
                    () -> assertEquals(4_096 + 2_048 + 512 + 1_024, component.getSize())
            );
        }

        @Test
        @DisplayName("Three-level deep hierarchy accumulates sizes correctly")
        void deepHierarchy_accumulatesSizesCorrectly() {
            Directory level1 = new Directory("L1");
            Directory level2 = new Directory("L2");
            Directory level3 = new Directory("L3");

            level3.add(new File("deep.bin", 1_000));
            level2.add(level3);
            level2.add(new File("mid.bin", 500));
            level1.add(level2);
            level1.add(new File("top.bin", 250));

            assertEquals(1_750, level1.getSize());
        }
    }
}
