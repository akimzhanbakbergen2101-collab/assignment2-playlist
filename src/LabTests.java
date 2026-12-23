public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // NORMAL
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        check("artist toString", aru.toString().equals("Aru Nova (pop, since 2018)"));
        Song a = new Song("A", aru, 185);
        Song b = new Song("B", aru, 60);
        Song c = new Song("C", aru, 5);
        check("duration 185 is 3:05", a.duration().equals("3:05"));

        Playlist list = new Playlist("Test", 3);
        check("add puts songs in order", list.add(a) && list.add(b) && list.add(c)
                && list.get(0) == a && list.get(1) == b && list.get(2) == c);
        check("totalSeconds is the sum", list.totalSeconds() == 250);
        list.playAll();
        check("playAll plays every song once", a.getPlays() == 1 && b.getPlays() == 1 && c.getPlays() == 1);
        b.play();
        b.like();
        check("likeRate is a double", b.likeRate() == 0.5);
        check("mostPlayed finds the song", list.mostPlayed() == b);
        check("moveUp swaps two songs", list.moveUp(2) && list.get(1) == c && list.get(2) == b);
        check("remove leaves no gap", list.remove(0) == a && list.getCount() == 2
                && list.get(0) == c && list.get(1) == b && list.get(2) == null);

        Playlist other = new Playlist("Other", 2);
        other.add(b);
        other.playAll();
        check("shared song has the same plays", list.get(1).getPlays() == 3 && other.get(0).getPlays() == 3);

        // COPY
        Song[] copy = list.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", copy.length == 2 && list.get(0) == c);

        // BOUNDARY
        check("debut years 1900 and 2026 are kept", new Artist("X", "pop", 1900).getDebutYear() == 1900
                && new Artist("X", "pop", 2026).getDebutYear() == 2026);
        check("active in the debut year", aru.isActiveIn(2018) && !aru.isActiveIn(2017));
        check("seconds 1 and 3600 are kept", new Song("S", aru, 1).getSeconds() == 1
                && new Song("S", aru, 3600).getSeconds() == 3600);
        check("capacity stays from 1 to 100", new Playlist("P", 0).getCapacity() == 1
                && new Playlist("P", 101).getCapacity() == 100);
        Playlist one = new Playlist("One", 1);
        check("full playlist rejects add", one.add(a) && !one.add(b) && one.getCount() == 1);
        Song once = new Song("Once", aru, 100);
        once.play();
        check("only one like per play", once.like() && !once.like() && once.getLikes() == 1);
        Playlist tie = new Playlist("Tie", 2);
        Song first = new Song("First", aru, 10);
        tie.add(first);
        tie.add(new Song("Second", aru, 10));
        check("mostPlayed returns the first on a tie", tie.mostPlayed() == first);
        Playlist empty = new Playlist("Empty", 5);
        check("empty playlist", empty.mostPlayed() == null && empty.totalSeconds() == 0
                && empty.getSongs().length == 0);

        // INVALID
        Artist badArtist = new Artist(" ", null, 1899);
        check("invalid artist is unknown", badArtist.toString().equals("Unknown artist (other)")
                && badArtist.getDebutYear() == 0 && !badArtist.isActiveIn(2020));
        Song badSong = new Song("", null, 3601);
        check("invalid song is unknown", badSong.getTitle().equals("Untitled")
                && badSong.getArtist().getName().equals("Unknown artist")
                && badSong.getSeconds() == 0 && badSong.duration().equals("-:--"));
        check("no like without plays", !badSong.like() && badSong.likeRate() == 0.0);
        check("null and duplicate are rejected", !list.add(null) && !list.add(b) && list.getCount() == 2);
        check("bad index returns null", list.get(-1) == null && list.get(2) == null
                && list.remove(-1) == null && list.remove(2) == null && list.getCount() == 2);
        check("moveUp rejects a bad index", !list.moveUp(0) && !list.moveUp(2)
                && list.get(0) == c && list.get(1) == b);
        check("blank playlist name", new Playlist("  ", 5).getName().equals("New playlist"));

        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}
