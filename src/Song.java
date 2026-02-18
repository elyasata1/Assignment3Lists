public class Song {
    public String title;
    public String artist;
    public double length;

    public Song(String t, String a, double l) {
        title = t;
        artist = a;
        length = l;
    }

    public String toString() {
        return title + " " + artist + " " + length;
    }

}
