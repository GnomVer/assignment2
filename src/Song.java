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

        if (artist == null)
            this.artist = new Artist(null, null, 0);
        else
            this.artist = artist;

        if (seconds <= 1 || seconds >= 3600)
            this.seconds = 0;
        else
            this.seconds = seconds;

        this.plays = 0;
        this.likes = 0;
    }

    public void play()
    {
        play++;
    }

    public boolean like()
    {

    }


    String getTitle()
    {
        return title;
    }
    Artist getArtist()
    {
        return artist;
    }
    int getSeconds()
    {
        return seconds;
    }
    int getPlays()
    {
        return plays;
    }
    int getLikes()
    {
        return likes;
    }
}
