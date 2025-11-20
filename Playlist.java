import java.util.*;

class Playlist {

    private String name;
    private List<String> tracks;

    public Playlist(String name) {
        this.name = name;
        this.tracks = new ArrayList<>();
    }

    public void addTrack(String track) {
        tracks.add(track);
    }

    public int size() {
        return tracks.size();
    }

    public List<String> getTracks() {
        return new ArrayList<>(tracks);
    }
}

class Main {
    public static void main(String[] args) {

        Playlist p = new Playlist("Rock");
        p.addTrack("Song 1");
        p.addTrack("Song 2");

        System.out.println(p.getTracks());
    }
}
