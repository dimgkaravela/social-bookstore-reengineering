package myy803.socialbookstore.datamodel.searchstrategies;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.formsdata.SearchDTO;
import myy803.socialbookstore.mappers.BookMapper;

public abstract class AbstractSearchStrategy implements SearchStrategy {

    @Autowired
    protected BookMapper bookMapper;

    @Override
    public ArrayList<BookDTO> search(SearchDTO searchDto, BookMapper bookMapper) {
        ArrayList<BookDTO> bookDtos = new ArrayList<>();
        
        if (searchDto.getTitle() != null) {
            List<Book> books = makeInitialListOfBooks(searchDto);

            boolean authorsMatch = true;

            for (Book book : books) {
                if (!searchDto.getAuthors().isEmpty()) {
                    authorsMatch = checkIfAuthorsMatch(searchDto, book);
                }
                if (authorsMatch) {
                    bookDtos.add(book.buildDto());
                }
            }
        }
        
        return bookDtos;
    }

    protected abstract List<Book> makeInitialListOfBooks(SearchDTO searchDto);

    protected abstract boolean checkIfAuthorsMatch(SearchDTO searchDto, Book book);
}
