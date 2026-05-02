package myy803.socialbookstore.datamodel.recomstrategies;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.mappers.BookMapper;

@Component
public class MostRequestedBooksStrategy extends AbstractRecommendationStrategy {

    @Autowired
    private BookMapper bookMapper;

    @Override
    protected List<BookDTO> retrieveRecommendedBooks(UserProfile userProfile) {
        List<Book> books = bookMapper.findAll();
        books = books.stream()
                .filter(book -> !book.getRequestingUsers().isEmpty()) // Exclude books with zero requests
                .sorted((b1, b2) -> Integer.compare(b2.getRequestingUsers().size(), b1.getRequestingUsers().size()))
                .collect(Collectors.toList());
        return books.stream()
                    .map(Book::buildDto)
                    .collect(Collectors.toList());
    }
}
