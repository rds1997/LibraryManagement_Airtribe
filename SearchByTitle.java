package class12_AirtribeAssignment;

import java.util.ArrayList;
import java.util.List;

public class SearchByTitle implements ISearchStrategy{
    private Library library;
    public SearchByTitle(Library library){
        this.library=library;
    }
    @Override
    public List<Book> Search(String test) {
        List<Book> matches = new ArrayList<>();
        for (var book : this.library.getBooks()) {
            if (book.getTitle().contains(test)) {
                matches.add(book);
            }
        }
        return matches;

    }
}