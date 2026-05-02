package myy803.socialbookstore.datamodel.searchstrategies;

import java.util.List;
import org.springframework.stereotype.Component;
import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.formsdata.SearchDTO;

@Component
public class CategoryAndTitleSearchStrategy extends AbstractSearchStrategy {

    @Override
    protected List<Book> makeInitialListOfBooks(SearchDTO searchDto) {
        return bookMapper.findByCategoryAndTitle(searchDto.getCategory(), searchDto.getTitle());
    }

    @Override
    protected boolean checkIfAuthorsMatch(SearchDTO searchDto, Book book) {
        return searchDto.getAuthors() == null || searchDto.getAuthors().isEmpty() || book.authorsListIncludes(searchDto.getAuthors());
    }
}
