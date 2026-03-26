package dev.gaurav.patterns.behavioral.iterator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Iterator pattern: {@link Playlist} and its iterators.
 */
@DisplayName("Iterator: Playlist traversal strategies")
class PlaylistIteratorTest {

    private Playlist playlist;
    private Song songA, songB, songC;

    @BeforeEach
    void setUp() {
        playlist = new Playlist("Rock Classics");
        songA = new Song("Bohemian Rhapsody", "Queen", 354);
        songB = new Song("Stairway to Heaven", "Led Zeppelin", 482);
        songC = new Song("Hotel California", "Eagles", 391);
        playlist.add(songA);
        playlist.add(songB);
        playlist.add(songC);
    }

    // -------------------------------------------------------------------------
    // Sequential iterator
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Sequential iterator (default)")
    class SequentialTests {

        @Test
        @DisplayName("Iterates songs in insertion order")
        void sequential_returnsInInsertionOrder() {
            List<Song> result = collect(playlist.iterator());
            assertEquals(List.of(songA, songB, songC), result);
        }

        @Test
        @DisplayName("Enhanced for-loop works via Iterable")
        void sequential_worksWithEnhancedForLoop() {
            List<Song> result = new ArrayList<>();
            for (Song s : playlist) {
                result.add(s);
            }
            assertEquals(3, result.size());
            assertEquals(songA, result.get(0));
        }

        @Test
        @DisplayName("hasNext() returns false after all elements are consumed")
        void sequential_hasNextFalseAfterExhaustion() {
            Iterator<Song> it = playlist.iterator();
            while (it.hasNext()) it.next();
            assertFalse(it.hasNext());
        }

        @Test
        @DisplayName("next() throws NoSuchElementException on exhausted iterator")
        void sequential_throwsOnExhaustedIterator() {
            Iterator<Song> it = playlist.iterator();
            while (it.hasNext()) it.next();
            assertThrows(NoSuchElementException.class, it::next);
        }

        @Test
        @DisplayName("Empty playlist iterator has no elements")
        void sequential_emptyPlaylist_hasNoElements() {
            Playlist empty = new Playlist("Empty");
            assertFalse(empty.iterator().hasNext());
        }
    }

    // -------------------------------------------------------------------------
    // Reverse iterator
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Reverse iterator")
    class ReverseTests {

        @Test
        @DisplayName("Iterates songs in reverse insertion order")
        void reverse_returnsInReverseOrder() {
            List<Song> result = collect(playlist.reverseIterator());
            assertEquals(List.of(songC, songB, songA), result);
        }

        @Test
        @DisplayName("Empty playlist reverse iterator has no elements")
        void reverse_emptyPlaylist_hasNoElements() {
            Playlist empty = new Playlist("Empty");
            assertFalse(empty.reverseIterator().hasNext());
        }

        @Test
        @DisplayName("next() throws NoSuchElementException on exhausted reverse iterator")
        void reverse_throwsOnExhaustedIterator() {
            Iterator<Song> it = playlist.reverseIterator();
            while (it.hasNext()) it.next();
            assertThrows(NoSuchElementException.class, it::next);
        }
    }

    // -------------------------------------------------------------------------
    // Artist-filter iterator
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Artist filter iterator")
    class ArtistFilterTests {

        @Test
        @DisplayName("Returns only songs by the matching artist")
        void artistFilter_returnsOnlyMatchingArtist() {
            playlist.add(new Song("Another One Bites the Dust", "Queen", 215));
            List<Song> result = collect(playlist.artistIterator("Queen"));

            assertAll(
                    () -> assertEquals(2, result.size()),
                    () -> assertTrue(result.stream().allMatch(s -> s.artist().equals("Queen")))
            );
        }

        @Test
        @DisplayName("Filter is case-insensitive")
        void artistFilter_isCaseInsensitive() {
            List<Song> result = collect(playlist.artistIterator("QUEEN"));
            assertEquals(1, result.size());
        }

        @Test
        @DisplayName("Returns no songs when no artist matches")
        void artistFilter_returnsEmptyForUnknownArtist() {
            Iterator<Song> it = playlist.artistIterator("The Beatles");
            assertFalse(it.hasNext());
        }

        @Test
        @DisplayName("next() throws NoSuchElementException when no match found")
        void artistFilter_throwsWhenNoMatch() {
            Iterator<Song> it = playlist.artistIterator("Unknown");
            assertThrows(NoSuchElementException.class, it::next);
        }
    }

    // -------------------------------------------------------------------------
    // Playlist aggregate
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Playlist aggregate")
    class PlaylistTests {

        @Test
        @DisplayName("size() returns the number of added songs")
        void size_returnsCorrectCount() {
            assertEquals(3, playlist.size());
        }

        @Test
        @DisplayName("isEmpty() returns false for non-empty playlist")
        void isEmpty_falseForNonEmpty() {
            assertFalse(playlist.isEmpty());
        }

        @Test
        @DisplayName("isEmpty() returns true for empty playlist")
        void isEmpty_trueForEmpty() {
            assertTrue(new Playlist("Empty").isEmpty());
        }

        @Test
        @DisplayName("add() throws NullPointerException for null song")
        void add_throwsForNull() {
            assertThrows(NullPointerException.class, () -> playlist.add(null));
        }

        @Test
        @DisplayName("Constructor throws for blank name")
        void constructor_throwsForBlankName() {
            assertThrows(IllegalArgumentException.class, () -> new Playlist(" "));
        }
    }

    // -------------------------------------------------------------------------
    // Helper
    // -------------------------------------------------------------------------

    private <T> List<T> collect(Iterator<T> it) {
        List<T> list = new ArrayList<>();
        it.forEachRemaining(list::add);
        return list;
    }
}
