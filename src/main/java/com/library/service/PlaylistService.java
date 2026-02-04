package com.library.service;

import com.library.model.Song;

import java.util.LinkedList;
import java.util.List;

public class PlaylistService {
    private List<Song> playlist = new LinkedList<>();

    public boolean addSong (String title, String artist, String duration) {

        if (title == null || title.isBlank() ||
                artist == null || artist.isBlank() ||
                duration == null || duration.isBlank()) {
            return false;
        }

        Song newSong = new Song(title, artist, duration);

        playlist.add(newSong);

        return true;
    }

    public List<Song> getPlaylist(){
        return playlist;
    }
}
