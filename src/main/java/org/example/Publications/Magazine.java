package org.example.Publications;

public class Magazine extends Publication {
    private String issueNumber;

    public Magazine(String title, String author, int year, String issueNumber) {
        super(title, author, year);
        this.issueNumber = issueNumber;
    }

    public String getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(String issueNumber) {
        this.issueNumber = issueNumber;
    }

    @Override
    public String getInfo() {
        return getClass().getSimpleName() + ": \"" + title + "\" #" + issueNumber + " (" + year + ")";
    }
}
