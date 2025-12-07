package in.rst11.girlypop.bot.models;

public class Draft {
    private final String author;
    private final Integer year;

    public Draft(String author, Integer year) {
        this.author = author;
        this.year = year;
    }

    public String getAuthor() {
        return author;
    }

    public Integer getYear() {
        return year;
    }
}

