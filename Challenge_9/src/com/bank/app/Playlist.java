package com.bank.app;
//Exercise 2 — Playlist of tracks
class Playlist {
    private final Track[] tracks;
    private int count;

    public Playlist(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }

        tracks = new Track[capacity];
        count = 0;
    }

    public void add(Track track) {
        if (count >= tracks.length) {
            throw new IllegalArgumentException("playlist full");
        }

        tracks[count] = track;
        count++;
    }

    public int totalSeconds() {
        int total = 0;

        for (int i = 0; i < count; i++) {
            total += tracks[i].getSeconds();
        }

        return total;
    }

    public Track findLongest() {
        if (count == 0) {
            return null;
        }

        Track longest = tracks[0];

        for (int i = 1; i < count; i++) {
            if (tracks[i].getSeconds() > longest.getSeconds()) {
                longest = tracks[i];
            }
        }

        return longest;
    }

    public Track findByArtist(String name) {
        for (int i = 0; i < count; i++) {
            if (tracks[i].getArtist().equalsIgnoreCase(name)) {
                return tracks[i];
            }
        }

        return null;
    }

    public void print() {
        System.out.println("Playlist (" + count + " tracks):");

        for (int i = 0; i < count; i++) {
            System.out.println("  " + (i + 1) + ". " + tracks[i]);
        }

        System.out.println("  Running time: " + formatTime(totalSeconds()));
    }

    public static String formatTime(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;

        return String.format("%d:%02d", minutes, seconds);
    }
}