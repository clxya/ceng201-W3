/**
 * SongNode.java

 * Represents a song of a playlist.

 * Your Name:        Mehmed Akif DAldal
 * Your Student ID:  250444057
 * Your Date:        10/19/2026
 */

public class SongNode {

    String title;
    SongNode prev;
    SongNode next;

    public SongNode(String title) {
        this.title = title;
        this.prev = null;
        this.next = null;
    }
}
