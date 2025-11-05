package Java_Assignment2.package_2;

public class PlaylistApp {
    public static void main(String[] args) {
            System.out.println("===PLAYLIST MANAGER===\n");

            MusicDemo p = new MusicDemo();
            p.addSong("Imagine - John Lennon");
            p.addSong("Billie Jean - Michael Jackson");
            p.addSong("Frédéric Jalaguier - I love Java");
            p.addSong("Marin Tusseau - IntelliJ is so bad");
            p.addSong("Armand Labernardière - VSCode is better");
            p.addSong(""); // Error test
            p.addSong("Amnar - I put 20 to Frédéric & Marin");
            p.showSongs();
            p.savePlaylist("src/Java_Assignment2/package_2/OutputPlaylist.txt");
        }
}