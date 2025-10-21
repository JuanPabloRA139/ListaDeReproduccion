public class Song {
    String name;
    int time;
    Song next;

    public Song(String name, int time) {
        this.name = name;
        this.time = time;
        this.next = null;
    }
}

