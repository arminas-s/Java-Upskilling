package com.bank.app;
//Exercise 2 — Playlist of tracks
public class Exercise2 {
    public static void main(String[] args) {
        Playlist playlist = new Playlist(5);

        playlist.add(new Track("Faded", "Alan Walker", 213));
        playlist.add(new Track("Levels", "Avicii", 200));
        playlist.add(new Track("Strobe", "deadmau5", 634));
        playlist.add(new Track("Clarity", "Zedd", 271));

        playlist.print();

        System.out.println("Longest : " + playlist.findLongest());
        System.out.println("Total   : " + Playlist.formatTime(playlist.totalSeconds()));

        Track found = playlist.findByArtist("zedd");
        System.out.println("BONUS: " + found);
    }
}