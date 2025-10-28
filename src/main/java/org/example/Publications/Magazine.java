package org.example.Publications;

public class Magazine extends Publication {
    private final String issueNumber;

    public Magazine(String title, String author, int year, String issueNumber) {
        super(title, author, year);
        this.issueNumber = issueNumber;
    }

    @Override
    public String getInfo() {
        return getClass().getSimpleName() + ": \"" + title + "\" #" + issueNumber + " (" + year + ")";
    }
}
