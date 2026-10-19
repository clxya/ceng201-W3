/**
 * Represents the doubly linked list for the music playlist.
 *
 * Your Name:        ______________________________
 * Your Student ID:  ______________________________
 * Your Date:        ______________________________
 */

public class MusicPlaylist {

    private SongNode head;
    private SongNode tail;
    private SongNode current;
    //create private instants of the doubly linked list:
    // -  head, tail and current

    // constructor: The head,tail and current should be initialized to null in the beginning
    public MusicPlaylist() {
        this.head = null;
        this.tail = null;
        this.current = null;

    }

    // Add a song to the end of the playlist
    public void addSong(String title) {
        SongNode newNode = new SongNode(title);

        if(this.head == null) {
            head = newNode;
            tail = newNode;
            current = newNode;
        }
        else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

    }


    // Remove a song from the playlist
    public void removeSong(String title) {
        SongNode temp = head;

        // 1. Şarkıyı listede bulalım
        while (temp != null && !temp.title.equals(title)) {
            temp = temp.next;
        }

        // 2. Şarkı bulunamadıysa mesaj göster ve çık
        if (temp == null) {
            System.out.println("The song isn't in the playlist");
            return;
        }

        System.out.println("Removed: " + temp.title);


        if (temp == head) {
            head = head.next;
            if (head != null) {
                head.prev = null;
            } else {
                tail = null;
            }
        }

        else if (temp == tail) {
            tail = tail.prev;
            if (tail != null) {
                tail.next = null;
            } else {
                head = null;
            }
        }

        else {
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
        }
    }


    // Move to the next song
    public void nextSong() {

        if (current != null && current.next != null) {
            current = current.next;
            System.out.println("Playing: " + current.title);
        }
        else {
            System.out.println("Already at the last song of the playlist.");
        }

    }


    // Move to the previous song
    public void previousSong() {

        if (current != null && current.prev != null) {
            current = current.prev;
            System.out.println("Playing: " + current.title);
        }
        else {
            System.out.println("It's first song of the playlist.");
        }

    }


    // Display the current song
    public void displayCurrentSong() {

        if (current != null) {
            System.out.println("Current song: " + current.title);
        }
    }


    // Display all songs
    public void displayPlaylist() {
        SongNode temp = head;
        while (temp != null) {
            System.out.print(temp.title);
            temp = temp.next;
        }
        System.out.println("END");
    }
}
