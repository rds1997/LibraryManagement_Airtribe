package class12_AirtribeAssignment;

import java.util.ArrayList;
import java.util.List;

/*
Library
 ├── List<Book>
 ├── List<Patron>
 ├── List<Loan>
 ├── SearchStrategy

Book
 ├── details
 ├── isAvailable
 ├── List<Observers> (for reservation)

Patron
 ├── borrowedBooks

Loan
 ├── book + patron + dates

SearchStrategy (interface)
 ├── SearchByTitle
 ├── SearchByAuthor
 ├── SearchByISBN

Observer (interface)
 ├── Patron (implements)
 */
import java.util.*;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private boolean isAvailable;

    // Observer list (for reservation system)
    private List<Observer> observers = new ArrayList<>();

    public Book(String title, String author, String isbn, int year) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = year;
        this.isAvailable = true;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getISBN() { return isbn; }
    public boolean isAvailable() { return isAvailable; }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
        if (available) notifyObservers();
    }

    // Observer methods
    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    private void notifyObservers() {
        for (Observer o : observers) {
            o.update(this);
        }
        observers.clear(); // clear after notifying
    }
}
