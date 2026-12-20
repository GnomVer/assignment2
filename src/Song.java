public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays;
    private int likes;

    Song(String title, Artist artist, int seconds)
    {
        if (title == null || title.isBlank())
            this.title = "Untitled";
        else
            this.title = title;

    }
}
