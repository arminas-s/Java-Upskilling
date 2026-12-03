package com.bank.app;
//Exercise 2 — Playlist of tracks
class Track {
    private final String title;
    private final String artist;
    private final int seconds;

    public Track(String title, String artist, int seconds) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be blank");
        }

        if (seconds <= 0) {
            throw new IllegalArgumentException("Length must be positive");
        }

        this.title = title;
        this.artist = artist;
        this.seconds = seconds;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getSeconds() {
        return seconds;
    }

    @Override
    public String toString() {
        int minutes = seconds / 60;
        int secs = seconds % 60;

        return String.format("%s by %s (%d:%02d)",
                title, artist, minutes, secs);
    }
}