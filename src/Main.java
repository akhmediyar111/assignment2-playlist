public class Main {
    public static void main(String[] args) {

        Artist joji = new Artist("Joji", "R&B", 2017);
        Artist bruno = new Artist("Bruno Mars", "Pop", 2010);

        Song song1 = new Song("Glimpse of Us", joji, 233);
        Song song2 = new Song("Slow Dancing in the Dark", joji, 209);
        Song song3 = new Song("Akhmediyar", bruno, 185);
        Song song4 = new Song("Talking to the Moon", bruno, 217);

        Artist invalidArtist = new Artist(null, "", 1800);
        Song invalidSong = new Song(null, null, -10);

        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);

        Playlist p1 = new Playlist("My Favorites", 5);
        Playlist p2 = new Playlist("Night Music", 5);

        p1.add(song1);
        p1.add(song2);
        p1.add(song3);

        p2.add(song3);
        p2.add(song4);

        p1.playAll();
        p1.playAll();
        p2.playAll();

        song1.like();
        song3.like();
        song3.like();

        System.out.println("\nPlaylist 1:");
        p1.printReport();

        System.out.println("\nPlaylist 2:");
        p2.printReport();

        System.out.println("\nShared song plays:");
        System.out.println(p1.get(2).getPlays());
        System.out.println(p2.get(0).getPlays());

        System.out.println("Same object: "
                + (p1.get(2) == p2.get(0)));

        System.out.println("\nMost played: "
                + p1.mostPlayed());

        p1.moveUp(2);
        System.out.println("\nAfter moveUp:");
        p1.printReport();

        p1.remove(0);
        System.out.println("\nAfter remove:");
        p1.printReport();

        Song[] copy = p1.getSongs();
        copy[0] = null;

        System.out.println("\nOriginal song after changing copy:");
        System.out.println(p1.get(0));
    }
}
