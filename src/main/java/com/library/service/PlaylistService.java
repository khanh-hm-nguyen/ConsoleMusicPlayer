package com.library.service;

import com.library.model.Song;

import java.util.LinkedList;
import java.util.List;

public class PlaylistService {
    private List<Song> playlist = new LinkedList<>();

    public void initData() {
        playlist.add(new Song("Shape of You", "Ed Sheeran", 3.53));
        playlist.add(new Song("Blinding Lights", "The Weeknd", 3.20));
        playlist.add(new Song("Bohemian Rhapsody", "Queen", 5.55));
        playlist.add(new Song("Hotel California", "Eagles", 6.30));
        playlist.add(new Song("Rolling in the Deep", "Adele", 3.48));
        System.out.println("--- Sample Playlist Loaded (5 Songs) ---");
    }

    public void addSong(Song song) {
        playlist.add(song);
    }

    public List<Song> getPlaylist(){
        return playlist;
    }
}
