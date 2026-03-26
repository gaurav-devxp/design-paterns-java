package dev.gaurav.patterns.behavioral.iterator;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Concrete Iterator — traverses songs from the last index down to 0.
 *
 * <p>Demonstrates that the same aggregate can support multiple traversal strategies
 * through different iterator implementations without changing {@link Playlist}.
 */
final class ReversePlaylistIterator implements Iterator<Song> {

    private final List<Song> songs;
    private int current;

    ReversePlaylistIterator(List<Song> songs) {
        this.songs = List.copyOf(songs);
        this.current = songs.size() - 1;
    }

    @Override
    public boolean hasNext() {
        return current >= 0;
    }

    @Override
    public Song next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more songs in playlist");
        }
        return songs.get(current--);
    }
}
