package class12_AirtribeAssignment;

import java.util.ArrayList;
import java.util.List;

public class SearchByISBN implements ISearchStrategy{
    private Library library;
    public SearchByISBN(Library library){
        this.library=library;
    }
    @Override
    public List<Book> Search(String test) {
        List<Book> matches = new ArrayList<>();
        for (var book : this.library.getBooks()) {
            if (book.getISBN().contains(test)) {
                matches.add(book);
            }
        }
        return matches;
    }
}
