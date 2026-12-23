public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists and songs ===");
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Echo", "rock", 2005);
        System.out.println(aru);
        System.out.println(steppe);
        System.out.println("Aru Nova active in 2017: " + aru.isActiveIn(2017));
        System.out.println("Aru Nova active in 2020: " + aru.isActiveIn(2020));

        Song lights = new Song("City Lights", aru, 185);
        Song rain = new Song("Summer Rain", aru, 204);
        Song akimzhan = new Song("Akimzhan", steppe, 241);
        Song road = new Song("Long Road", steppe, 312);
        System.out.println("Same artist object: " + (lights.getArtist() == rain.getArtist()));

        System.out.println();
        System.out.println("=== Invalid data ===");
        Artist badArtist = new Artist("   ", null, 1500);
        Song badSong = new Song(null, null, -20);
        System.out.println(badArtist);
        System.out.println(badSong);

        System.out.println();
        System.out.println("=== Two playlists share one song ===");
        Playlist morning = new Playlist("Morning", 5);
        morning.add(lights);
        morning.add(rain);
        morning.add(akimzhan);
        Playlist trip = new Playlist("Road trip", 3);
        trip.add(road);
        trip.add(akimzhan);
        System.out.println("Add the same song again: " + morning.add(lights));

        morning.playAll();
        morning.playAll();
        trip.playAll();

        akimzhan.like();
        akimzhan.like();
        lights.like();
        road.like();
        System.out.println("Second like after one play: " + road.like());
        System.out.println("Like rate of City Lights: " + lights.likeRate());

        morning.printReport();
        System.out.println();
        trip.printReport();

        System.out.println();
        System.out.println("=== The shared song ===");
        System.out.println("Same object: " + (morning.get(2) == trip.get(1)));
        System.out.println("Plays in Morning: " + morning.get(2).getPlays());
        System.out.println("Plays in Road trip: " + trip.get(1).getPlays());

        System.out.println();
        System.out.println("=== mostPlayed, moveUp, remove ===");
        System.out.println("Most played: " + morning.mostPlayed());
        System.out.println("Move song 3 up: " + morning.moveUp(2));
        morning.printReport();
        System.out.println("Removed: " + morning.remove(0));
        morning.printReport();

        System.out.println();
        System.out.println("=== getSongs returns a copy ===");
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("In the copy: " + copy[0]);
        System.out.println("In the playlist: " + morning.get(0));
    }
}
