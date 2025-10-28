package org.example.Publications;

public class Book extends Publication {
    private final String genre;

    public Book(String title, String author, int year, String genre) {
        super(title, author, year);
        this.genre = genre;
    }

    @Override
    public String getInfo() {
        return getClass().getSimpleName() + ": \"" + title + "\" (" + year + "), author — " + author + ", genre: " + genre;
    }
}
