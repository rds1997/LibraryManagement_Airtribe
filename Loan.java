package class12_AirtribeAssignment;

import java.util.Date;

import java.time.LocalDate;

public class Loan {
    private Book book;
    private Patron patron;
    private LocalDate issueDate;
    private LocalDate dueDate;

    public Loan(Book book, Patron patron) {
        this.book = book;
        this.patron = patron;
        this.issueDate = LocalDate.now();
        this.dueDate = issueDate.plusDays(7); // simple rule
    }

    public Book getBook() { return book; }
    public Patron getPatron() { return patron; }
}
