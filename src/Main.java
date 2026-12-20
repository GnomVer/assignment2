public class Main {
    public static void main(String[] args)
    {
        Artist artist1 = new Artist("Fakemink", "trap", 2024);
        Song song = new Song("Music and me", artist1, 211);
        System.out.println(song);
    }

}
