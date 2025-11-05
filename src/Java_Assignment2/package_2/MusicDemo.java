package Java_Assignment2.package_2;

import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class MusicDemo implements PlaylistManager {

    private ArrayList<String> songs = new ArrayList<>();

    @Override
    public void addSong(String songName) {
        if (songName == null || songName.isEmpty()) {
            System.out.println("Error : song name is null or empty");
            return;
        }
        songs.add(songName);
        System.out.println("Song add " + songName);
    }

    @Override
    public void showSongs() {
        if (songs.isEmpty()) {
            System.out.println("Playlist empty");
        } else {
            System.out.println("\nList of song");
            for (int i = 0; i < songs.size(); i++) {
                System.out.println((i + 1) + ". " + songs.get(i));
            }
        }
    }

    @Override
    public void savePlaylist(String fileName) {
        try {
            FileWriter w = new FileWriter(fileName);
            for (String s : songs) w.write(s + "\n");
            w.close();
            System.out.println("\nPlaylist saved in " + fileName);
        } catch (IOException e) {
            System.out.println("Error of saving");
        }
    }
}

