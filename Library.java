package class12_AirtribeAssignment;

import java.util.List;

import java.util.*;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Patron> patrons = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    private ISearchStrategy searchStrategy;

    // Book management
    public void addBook(Book book) {
        books.add(book);
    }
    public List<Book> getBooks() {
        return books;
    }

    public void removeBook(String isbn) {
        books.removeIf(b -> b.getISBN().equals(isbn));
    }

    // Patron management
    public void addPatron(Patron patron) {
        patrons.add(patron);
    }

    // Search
    public void setSearchStrategy(ISearchStrategy strategy) {
        this.searchStrategy = strategy;
    }

    public List<Book> search(String query) {
        if (searchStrategy == null) return new ArrayList<>();
        return searchStrategy.Search(query);
    }

    // Lending
    public void checkoutBook(String isbn, String patronId) {
        Book book = findBook(isbn);
        Patron patron = findPatron(patronId);

        if (book == null || patron == null) return;

        if (!book.isAvailable()) {
            System.out.println("Book not available. You can reserve it.");
            book.addObserver(patron);
            return;
        }

        book.setAvailable(false);
        Loan loan = new Loan(book, patron);
        loans.add(loan);
        patron.borrowBook(book);
    }

    public void returnBook(String isbn, String patronId) {
        Book book = findBook(isbn);
        Patron patron = findPatron(patronId);

        if (book == null || patron == null) return;

        book.setAvailable(true);
        patron.returnBook(book);

        loans.removeIf(l -> l.getBook().equals(book) && l.getPatron().equals(patron));
    }

    private Book findBook(String isbn) {
        for (Book b : books) {
            if (b.getISBN().equals(isbn)) return b;
        }
        return null;
    }

    private Patron findPatron(String id) {
        for (Patron p : patrons) {
            if (p.getId().equals(id)) return p;
        }
        return null;
    }
}