package hust.soict.dsai.aims.media;

import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.interfaces.Playable;
import java.util.ArrayList;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();
    public CompactDisc() {
        super();
    }

    public CompactDisc(int id, String title, String category,
                       float cost, String director, String artist) {
        super(id, title, category, cost, 0, director);
        this.artist = artist;
    }
    public String getArtist() { return artist; }

    @Override
    public int getLength() {
        int total = 0;
        for (Track t : tracks) {
            total += t.getLength();
        }
        return total;
    }
    public void addTrack(Track track) {
        if (tracks.contains(track)) {
            System.out.println("Track " + track.getTitle()
                             + " is already in this CD!");
        } else {
            tracks.add(track);
            System.out.println("Track " + track.getTitle() + " added.");
        }
    }

    public void removeTrack(Track track) {
        if (tracks.contains(track)) {
            tracks.remove(track);
            System.out.println("Track " + track.getTitle() + " removed.");
        } else {
            System.out.println("Track " + track.getTitle() + " is not in this CD!");
        }
    }

    @Override
    public void play() throws PlayerException {
        if (this.getLength() > 0) {
            for (Track track : tracks) {
                try {
                    track.play();
                } catch (PlayerException e) {
                    throw e;
                }
            }
        } else {
            throw new PlayerException("ERROR: CD length is non-positive!");
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CD - ID: ").append(getId())
          .append(", Title: ").append(getTitle())
          .append(", Category: ").append(getCategory())
          .append(", Artist: ").append(artist)
          .append(", Director: ").append(getDirector())
          .append(", Length: ").append(getLength())
          .append(", Cost: ").append(getCost())
          .append("\n  Tracks:");
        for (Track t : tracks) {
            sb.append("\n    - ").append(t.toString());
        }
        return sb.toString();
    }
}