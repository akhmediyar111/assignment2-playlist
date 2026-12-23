public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(boolean condition, String name) {
        if (condition) {
            System.out.println("PASS: " + name);
            passed++;
        } else {
            System.out.println("FAIL: " + name);
            failed++;
        }
    }

    public static void main(String[] args) {

        Artist a = new Artist("Joji", "Pop", 2017);
        Song s1 = new Song("Test Song", a, 185);
        Song s2 = new Song("Second Song", a, 120);
        Playlist p = new Playlist("Music", 3);

        // Normal tests
        check(a.getName().equals("Joji"), "Artist name");
        check(a.isActiveIn(2020), "Artist active");
        check(s1.duration().equals("3:05"), "Song duration");

        s1.play();
        check(s1.getPlays() == 1, "Play song");

        s1.like();
        check(s1.getLikes() == 1, "Like song");

        p.add(s1);
        p.add(s2);

        check(p.getCount() == 2, "Add songs");
        check(p.totalSeconds() == 305, "Total seconds");
        check(p.mostPlayed() == s1, "Most played");

        // Boundary tests
        Artist b = new Artist("Test", "Rock", 1900);
        check(b.getDebutYear() == 1900, "Minimum year");

        Song longest = new Song("Long", a, 3600);
        check(longest.getSeconds() == 3600, "Maximum duration");

        Playlist small = new Playlist("Small", 0);
        check(small.getCapacity() == 1, "Minimum capacity");

        // Invalid tests
        Artist invalid = new Artist(null, "", 1800);
        check(invalid.getName().equals("Unknown artist"),
                "Invalid artist");

        check(!p.add(s1), "Duplicate song");
        check(p.get(-1) == null, "Invalid index");

        // Copy test
        Song[] copy = p.getSongs();
        copy[0] = null;

        check(p.get(0) == s1, "Array copy protection");

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);
    }
}