package org.example.Publications;

public class Book extends Publication {
    private String genre;

    public Book(String title, String author, int year, String genre) {
        super(title, author, year);
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String getInfo() {
        return getClass().getSimpleName() + ": \"" + title + "\" (" + year + "), author — " + author + ", genre: " + genre;
    }
}
