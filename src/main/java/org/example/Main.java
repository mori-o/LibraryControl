package org.example;

import org.example.Library.Library;
import org.example.Publications.Book;
import org.example.Publications.Magazine;
import org.example.Publications.Newspaper;
import org.example.Publications.Publication;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println(
                """
                Choose one of the following actions:
                1 - Add book
                2 - Add magazine
                3 - Add newspaper
                4 - Remove publication
                5 - Show all publications
                6 - Find by name
                7 - Find by author
                8 - Save to file
                9 - Load from file
                10 - Exit
                """
        );
        Library library = new Library();
        String title, author, genre, issueNumber, path;
        List<Publication> publications;
        LocalDate releaseDate;
        int year;
        String input = scanner.nextLine();
        while (true) {
            switch (input) {
                case "1":
                    System.out.print("Enter title: ");
                    title = scanner.nextLine();
                    System.out.print("Enter author: ");
                    author = scanner.nextLine();
                    System.out.print("Enter year: ");
                    try {
                        year = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter genre: ");
                        genre = scanner.nextLine();
                        Book book = new Book(title, author, year, genre);
                        library.addPublication(book);
                    } catch (NumberFormatException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "2":
                    System.out.print("Enter title: ");
                    title = scanner.nextLine();
                    System.out.print("Enter author: ");
                    author = scanner.nextLine();
                    System.out.print("Enter year: ");
                    try {
                        year = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter issue number: ");
                        issueNumber = scanner.nextLine();
                        Magazine magazine = new Magazine(title, author, year, issueNumber);
                        library.addPublication(magazine);
                    } catch (NumberFormatException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "3":
                    System.out.print("Enter title: ");
                    title = scanner.nextLine();
                    System.out.print("Enter author: ");
                    author = scanner.nextLine();
                    System.out.print("Enter year: ");
                    try {
                        year = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter release date: ");
                        releaseDate = LocalDate.parse(scanner.nextLine());
                        Newspaper newspaper = new Newspaper(title, author, year, releaseDate);
                        library.addPublication(newspaper);
                    }  catch (DateTimeParseException | NumberFormatException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "4":
                    if (!library.isEmpty()) {
                        System.out.print("Enter title: ");
                        title = scanner.nextLine();
                        if (library.removePublication(title)) {
                            System.out.println("Publication successfully removed");
                        } else {
                            System.out.println("Publication was not found");
                        }
                    } else {
                        System.out.println("There is no any publication with that title");
                    }
                    break;
                case "5":
                    library.printAll();
                    break;
                case "6":
                    System.out.print("Enter title: ");
                    title = scanner.nextLine();
                    publications = library.findByTitle(title);
                    if  (!publications.isEmpty()) {
                        for (Publication p : publications) {
                            System.out.println(p.getInfo());
                        }
                    } else {
                        System.out.println("No such publication");
                    }
                    break;
                case "7":
                    System.out.print("Enter author: ");
                    author = scanner.nextLine();
                    publications = library.findByAuthor(author);
                    if  (!publications.isEmpty()) {
                        for (Publication p : publications) {
                            System.out.println(p.getInfo());
                        }
                    } else {
                        System.out.println("No such publication");
                    }
                    break;
                case "8":
                    System.out.print("Enter path to file: ");
                    path = scanner.nextLine();
                    try {
                        library.saveToFile(path);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case "9":
                    System.out.print("Enter path to file: ");
                    path = scanner.nextLine();
                    library.loadFromFile(path);
                    break;
                case "10":
                    System.exit(0);
                default:
                    System.out.println("Invalid input!");
                    break;
            }
            input = scanner.nextLine();
        }
    }
}

//Publication класс
//public abstract String getInfo();
//Book — содержит поле genre;
//Magazine — содержит поле issueNumber (номер выпуска);
//Newspaper — содержит поле date (дата выпуска, LocalDate).
//public interface FileManager {
//    void saveToFile(String filename);
//    void loadFromFile(String filename);
//}
//1. Добавить книгу
//2. Добавить журнал
//3. Добавить газету
//4. Показать все издания
//5. Найти по названию
//6. Найти по автору
//7. Сохранить в файл
//8. Загрузить из файла
//9. Выход
//Создай класс Library:
//хранит коллекцию List<Publication>;
//реализует интерфейс FileManager;
//содержит методы:
//addPublication(Publication p)
//removePublication(String title)
//findByTitle(String title)
//findByAuthor(String author)
//printAll()
//Методы поиска должны возвращать список подходящих изданий.
