public class Artist {
    private String name;
    private String genre;
    private int debutYear;

    Artist(String name, String genre, int debutYear)
    {
        if(name == null || name.isBlank())
            this.name = "Unkown artist";
        else
            this.name = name;

        if (genre == null || genre.isBlank())
            this.genre = "other";
        else
            this.genre = genre;

    }

}
