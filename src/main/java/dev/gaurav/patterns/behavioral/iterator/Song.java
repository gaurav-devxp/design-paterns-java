package dev.gaurav.patterns.behavioral.iterator;

import java.util.Objects;

/**
 * Immutable value object representing a song in a playlist.
 *
 * @param title  the song title
 * @param artist the performing artist
 * @param durationSeconds the duration of the song in seconds
 */
public record Song(String title, String artist, int durationSeconds) {

    public Song {
        Objects.requireNonNull(title, "title must not be null");
        Objects.requireNonNull(artist, "artist must not be null");
        if (durationSeconds <= 0) {
            throw new IllegalArgumentException("durationSeconds must be positive");
        }
    }

    @Override
    public String toString() {
        return "'%s' by %s (%ds)".formatted(title, artist, durationSeconds);
    }
}
