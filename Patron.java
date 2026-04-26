package class12_AirtribeAssignment;

import java.util.*;

public class Patron implements Observer {
    private String id;
    private String name;
    private List<Book> borrowedBooks = new ArrayList<>();

    public Patron(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    @Override
    public void update(Book book) {
        System.out.println("Notification: Book available -> " + book.getTitle() + " for " + name);
    }

    public String getId() { return id; }
}
