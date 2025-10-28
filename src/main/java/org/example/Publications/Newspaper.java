package org.example.Publications;

import java.time.LocalDate;

public class Newspaper extends Publication {
    private LocalDate releaseDate;

    public Newspaper(String title, String author, int year, LocalDate releaseDate) {
        super(title, author, year);
        this.releaseDate = releaseDate;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    @Override
    public String getInfo() {
        return getClass().getSimpleName() + ": " + title + "\" from " + releaseDate + " by " + author;
    }
}
