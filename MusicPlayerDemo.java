/**
 * MusicPlayerDemo.java
 *
 * Tests the playlist

 */
public class MusicPlayerDemo {

    public static void main(String[] args) {

        MusicPlaylist playlist = new MusicPlaylist();

        playlist.addSong("Shape of You - Ed Sheeran");
        playlist.addSong("Save Me - Seyfi Dayı");
        playlist.addSong("Snap - Manifest");
        playlist.addSong("like Kökan - Kökan Abi");

        System.out.println("==PLAYLIST==");
        playlist.displayPlaylist();
        System.out.println();

        System.out.println("==PLAYING==");
        playlist.displayCurrentSong();
        System.out.println();

        System.out.println("=== NEXT SONG TO PLAY ===");
        playlist.nextSong();
        System.out.println();

        System.out.println("=== AFTER REMOVING Shape of You SONG ===");
        playlist.removeSong("Snap - Manifest");
        playlist.displayPlaylist();
        System.out.println();


    }
}