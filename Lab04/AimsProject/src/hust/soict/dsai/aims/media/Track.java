package hust.soict.dsai.aims.media;

import hust.soict.dsai.aims.interfaces.Playable;

public class Track implements Playable {
    private String title;
    private int length;
    public Track() {}

    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }
    public String getTitle() { return title; }
    public int getLength() { return length; }

    @Override
    public void play() {
        if (this.length <= 0) {
            System.out.println("Track " + this.title + " cannot be played!");
        } else {
            System.out.println("Playing track: " + this.title);
            System.out.println("Track length: " + this.length);
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Track)) return false;
        Track other = (Track) obj;
        return this.title.equals(other.title)
            && this.length == other.length;
    }

    @Override
    public String toString() {
        return "Track: " + title + " - Length: " + length;
    }
}