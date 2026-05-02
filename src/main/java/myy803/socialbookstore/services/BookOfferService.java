package myy803.socialbookstore.services;

import java.util.List;

import myy803.socialbookstore.datamodel.BookCategory;
import myy803.socialbookstore.formsdata.BookDTO;

public interface BookOfferService {
    List<BookDTO> getBookOffersForUser(String username);
    List<BookCategory> getAllBookCategories();
    void saveBookOffer(String username, BookDTO bookOfferDto);
    void deleteBookOffer(int bookId);
}
