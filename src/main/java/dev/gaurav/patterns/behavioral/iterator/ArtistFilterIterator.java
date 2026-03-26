package dev.gaurav.patterns.behavioral.iterator;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Concrete Iterator — yields only songs by a specific artist (case-insensitive).
 *
 * <p>Illustrates a <em>filtered iterator</em>: the client iterates using the same
 * {@link Iterator} API without knowing filtering is happening internally.
 */
final class ArtistFilterIterator implements Iterator<Song> {

    private final List<Song> songs;
    private final String artist;
    private int current = 0;
    private Song next = null;

    ArtistFilterIterator(List<Song> songs, String artist) {
        this.songs = List.copyOf(songs);
        this.artist = artist;
        advance();
    }

    @Override
    public boolean hasNext() {
        return next != null;
    }

    @Override
    public Song next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more songs by artist: " + artist);
        }
        Song result = next;
        advance();
        return result;
    }

    private void advance() {
        next = null;
        while (current < songs.size()) {
            Song candidate = songs.get(current++);
            if (candidate.artist().equalsIgnoreCase(artist)) {
                next = candidate;
                break;
            }
        }
    }
}
