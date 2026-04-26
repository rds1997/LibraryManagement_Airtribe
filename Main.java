package class12_AirtribeAssignment;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("Clean Code", "Robert Martin", "123", 2008);
        Book b2 = new Book("Effective Java", "Joshua Bloch", "456", 2018);

        library.addBook(b1);
        library.addBook(b2);

        Patron p1 = new Patron("1", "Raman");
        Patron p2 = new Patron("2", "Aman");

        library.addPatron(p1);
        library.addPatron(p2);

        // Strategy usage
        library.setSearchStrategy(new SearchByTitle(library));
        System.out.println(library.search("Clean"));

        // Lending
        library.checkoutBook("123", "1");

        // Reservation
        library.checkoutBook("123", "2"); // will subscribe

        // Return → triggers notification
        library.returnBook("123", "1");
    }
}
