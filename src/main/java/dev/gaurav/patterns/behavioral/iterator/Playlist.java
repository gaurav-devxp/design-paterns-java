package dev.gaurav.patterns.behavioral.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/**
 * Aggregate — a song playlist that produces different iterator types.
 *
 * <p><b>Pattern:</b> Iterator
 *
 * <p><b>Intent:</b> Provide a way to access the elements of an aggregate object sequentially
 * without exposing its underlying representation.
 *
 * <p><b>Problem it solves:</b> Client code that traverses a playlist should not depend on
 * whether the songs are stored in an array, a linked list, or fetched from a database.
 * It should also be easy to add new traversal strategies (shuffle, reverse, filtered) without
 * modifying either the playlist or the client. The Iterator pattern separates collection
 * storage from traversal logic.
 *
 * <p><b>Java context:</b> Java's {@link java.util.Iterator} and {@link Iterable} interfaces
 * are a direct realisation of this pattern. This example builds on top of them:
 * the {@code Playlist} produces different iterator implementations for the same data,
 * demonstrating why the pattern matters even in a language with first-class iterator support.
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>To access an aggregate's contents without exposing its internal structure</li>
 *   <li>To support multiple simultaneous traversals of the same aggregate</li>
 *   <li>To provide a uniform interface for traversing different aggregate structures</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Overkill for simple, single-purpose collections</li>
 *   <li>External iterators put control in the client; internal iterators (forEach) are simpler
 *       but less flexible</li>
 * </ul>
 */
public final class Playlist implements Iterable<Song> {

    private final String name;
    private final List<Song> songs = new ArrayList<>();

    /**
     * @param name the playlist name (must not be null or blank)
     */
    public Playlist(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("playlist name must not be blank");
        }
        this.name = name;
    }

    /**
     * Adds a song to the end of the playlist.
     *
     * @param song the song to add (must not be null)
     */
    public void add(Song song) {
        songs.add(Objects.requireNonNull(song, "song must not be null"));
    }

    /** @return the number of songs in the playlist */
    public int size() {
        return songs.size();
    }

    /** @return {@code true} if the playlist has no songs */
    public boolean isEmpty() {
        return songs.isEmpty();
    }

    public String getName() {
        return name;
    }

    /**
     * Returns the default (sequential) iterator — satisfies {@link Iterable} and enables
     * use in enhanced for-loops.
     */
    @Override
    public Iterator<Song> iterator() {
        return new SequentialPlaylistIterator(songs);
    }

    /**
     * Returns an iterator that traverses songs in reverse order (last added → first added).
     *
     * @return a reverse iterator
     */
    public Iterator<Song> reverseIterator() {
        return new ReversePlaylistIterator(songs);
    }

    /**
     * Returns an iterator that traverses only songs by the specified artist.
     *
     * @param artist the artist to filter by (case-insensitive)
     * @return a filtered iterator
     */
    public Iterator<Song> artistIterator(String artist) {
        return new ArtistFilterIterator(songs, artist);
    }
}
