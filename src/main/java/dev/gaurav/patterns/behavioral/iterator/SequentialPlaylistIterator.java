package dev.gaurav.patterns.behavioral.iterator;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Concrete Iterator — traverses songs from index 0 to the end.
 */
final class SequentialPlaylistIterator implements Iterator<Song> {

    private final List<Song> songs;
    private int current = 0;

    SequentialPlaylistIterator(List<Song> songs) {
        this.songs = List.copyOf(songs);  // snapshot — iteration is unaffected by external mutation
    }

    @Override
    public boolean hasNext() {
        return current < songs.size();
    }

    @Override
    public Song next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more songs in playlist");
        }
        return songs.get(current++);
    }
}
