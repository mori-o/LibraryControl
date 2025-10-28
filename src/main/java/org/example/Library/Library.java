package org.example.Library;

import org.example.Publications.Book;
import org.example.Publications.Magazine;
import org.example.Publications.Newspaper;
import org.example.Publications.Publication;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Library implements FileManager {
    private final List<Publication> publications = new ArrayList<>();
    private FileManager fileManager;

    public void addPublication(Publication p) {
        publications.add(p);
    }

    public boolean isEmpty() {
        return publications.isEmpty();
    }

    public boolean removePublication(String title) {
//        int counter = 0;
//        for (Publication p : publications) {
//            if (p.getTitle().equals(title)) {
//                publications.remove(p);
//                counter++;
//            }
//        }
//        return counter != 0;
        return publications.removeIf(p -> p.getTitle().equals(title));
    }

    public List<Publication> findByTitle(String title) {
        List<Publication> newPublications = new ArrayList<>();
        for (Publication p : publications) {
            if (p.getTitle().equals(title)) {
                newPublications.add(p);
            }
        }
        return newPublications;
    }

    public List<Publication> findByAuthor(String author) {
        List<Publication> newPublications = new ArrayList<>();
        for (Publication p : publications) {
            if (p.getAuthor().equals(author)) {
                newPublications.add(p);
            }
        }
        return newPublications;
    }

    public void printAll() {
        if (publications.isEmpty()) {
            System.out.println("(empty)");
        } else {
            for (Publication p : publications) {
                System.out.println(p.getInfo());
            }
        }
    }

    @Override
    public void saveToFile(String path) throws IOException {
        File file = new File(path);
        if (path.endsWith(".txt") && file.exists()) {
            if (!file.delete()) {
                System.err.println("Error: could not delete file " + path);
            }
        }
        if (file.createNewFile()) {
            try (FileWriter fw = new FileWriter(file)) {
                for (Publication p : publications) {
                    fw.write(p.getClass().getSimpleName() + "|" + p.getTitle() + "|" + p.getAuthor() + "|" + p.getYear() + "\n");
                }
            }
        }
    }

    @Override
    public void loadFromFile(String path) {
        File file = new File(path);
        if (path.endsWith(".txt") && file.exists() && file.canRead()) {
            try (Scanner reader = new Scanner(file)) {
                while (reader.hasNextLine()) {
                    String line = reader.nextLine();
                    String[] parts = line.split("\\|");
                    if  (parts.length != 5) continue;
                    switch (parts[0].toLowerCase()) {
                        // можно кечнуть ошибки на парсинге
                        case "book":
                            Book book = new Book(parts[1], parts[2], Integer.parseInt(parts[3]), parts[4]);
                            publications.add(book);
                            break;
                        case "magazine":
                            Magazine magazine = new Magazine(parts[1], parts[2], Integer.parseInt(parts[3]), parts[4]);
                            publications.add(magazine);
                            break;
                        case  "newspaper":
                            Newspaper newspaper = new Newspaper(parts[1], parts[2], Integer.parseInt(parts[3]), LocalDate.parse(parts[4]));
                            publications.add(newspaper);
                            break;
                        default:
                            System.out.println("Unknown publication: " + parts[0]);
                            break;
                    }
                }
            } catch (FileNotFoundException e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
    }
}
