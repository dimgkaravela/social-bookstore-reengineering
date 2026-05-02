package myy803.socialbookstore.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.socialbookstore.datamodel.Book;
//import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.datamodel.BookCategory;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.mappers.BookAuthorMapper;
import myy803.socialbookstore.mappers.BookCategoryMapper;
import myy803.socialbookstore.mappers.BookMapper;
//import myy803.socialbookstore.mappers.BookMapper;
import myy803.socialbookstore.mappers.UserProfileMapper;

@Service
public class BookOfferServiceImpl implements BookOfferService {

    @Autowired
    private UserProfileMapper userProfileMapper;

    @Autowired
    private BookCategoryMapper bookCategoriesMapper;
    
    @Autowired
    private BookCategoryMapper bookCategoryMapper;

    @Autowired
    private BookAuthorMapper bookAuthorMapper;
    
    @Autowired
   private BookMapper bookMapper;

    @Override
    public List<BookDTO> getBookOffersForUser(String username) {
        Optional<UserProfile> optUserProfile = userProfileMapper.findById(username);
        UserProfile userProfile = optUserProfile.orElseThrow(() -> new IllegalArgumentException("User not found"));
        
        return userProfile.buildBookOffersDtos();
    }

    @Override
    public List<BookCategory> getAllBookCategories() {
        return bookCategoryMapper.findAll();
    }

    @Override
    public void saveBookOffer(String username, BookDTO bookOfferDto) {
    	Optional<UserProfile> optUserProfile = userProfileMapper.findById(username);
		UserProfile userProfile = optUserProfile.get();
		userProfile.addBookOffer(bookOfferDto.buildBookOffer(bookAuthorMapper, bookCategoriesMapper));
		
		userProfileMapper.save(userProfile);
    }

    @Override
    public void deleteBookOffer(int bookId) {
        Book book = bookMapper.findById(bookId).orElseThrow(() -> new IllegalArgumentException("Book offer not found"));

        // Remove all associated users who have requested this book
        for (UserProfile requestingUser : book.getRequestingUsers()) {
            requestingUser.getRequestedBooks().remove(book); // 
            userProfileMapper.save(requestingUser); 
        }
        bookMapper.deleteById(bookId);
        System.err.println("Delete Book Offer for book id: " + bookId);
    }

}
