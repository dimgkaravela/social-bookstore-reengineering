package myy803.socialbookstore.datamodel.recomstrategies;

import java.util.List;

import org.springframework.stereotype.Component;

import java.util.ArrayList;

import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.BookDTO;

@Component
public class FavouriteCategoriesAndAuthorsStrategy extends AbstractRecommendationStrategy {

    @Override
    protected List<BookDTO> retrieveRecommendedBooks(UserProfile userProfile) {
        ArrayList<BookDTO> bookDtos = new ArrayList<>();
        bookDtos.addAll(userProfile.getBooksOfFavouriteCategories());
        bookDtos.addAll(userProfile.getBooksFromFavouriteAuthors());
        return bookDtos;
    }
}
