package myy803.socialbookstore.services;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.formsdata.UserProfileDTO;
import myy803.socialbookstore.mappers.BookMapper;
import myy803.socialbookstore.mappers.UserProfileMapper;

@Service
public class RequestServiceImpl implements RequestService {

    @Autowired
    private BookMapper bookMapper;

    @Autowired
    private UserProfileMapper userProfileMapper;
   
    
    @Override
    public void requestBook(int bookId) {
        String username = getCurrentUsername();
        Book requestedBook = bookMapper.findById(bookId).orElseThrow();
        UserProfile userProfile = userProfileMapper.findById(username).orElseThrow();
        requestedBook.addRequestingUser(userProfile);
        bookMapper.save(requestedBook);
    }

    @Override
    public List<BookDTO> getUserBookRequests() {
        String username = getCurrentUsername();
        UserProfile userProfile = userProfileMapper.findById(username).orElseThrow();
        return userProfile.buildBookRequestsDtos();
    }

    @Override
    public List<UserProfileDTO> getRequestingUsersForBook(int bookId) {
        Book book = bookMapper.findById(bookId).orElseThrow();
        return book.getRequestingUserProfileDtos();
    }

    public String getCurrentUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("Authentication: " + auth);
        System.out.println("Authenticated: " + (auth != null && auth.isAuthenticated()));
        if (auth == null || !auth.isAuthenticated()) {
            throw new IllegalStateException("No authenticated user found");
        }
        return auth.getName();
    }
    
    public void acceptRequest(String username, int bookId) {
        UserProfile userProfile = userProfileMapper.findById(username).orElseThrow();
        Book book = bookMapper.findById(bookId).orElseThrow(() -> new IllegalArgumentException("Book not found"));

        // Ensure the user has actually requested this book
        if (!userProfile.getRequestedBooks().contains(book)) {
            throw new IllegalStateException("The user has not requested this book");
        }  

        book.getRequestingUsers().remove(userProfile);
        userProfile.getRequestedBooks().remove(book);
        userProfileMapper.save(userProfile);
        bookMapper.delete(book);
        System.err.println("User " + username + " has been accepted for book id: " + bookId);
        System.err.println("Book offer with id " + bookId + " has been deleted.");
    }
    
    @Override
    public void deleteBookRequest(int bookId) {
    	String username = getCurrentUsername();
    	UserProfile userProfile = userProfileMapper.findById(username).orElseThrow();
        Book requestedBook = bookMapper.findById(bookId).orElseThrow(() -> new IllegalArgumentException("Book not found"));
        userProfile.getRequestedBooks().remove(requestedBook);
        userProfileMapper.save(userProfile);
        requestedBook.getRequestingUsers().remove(userProfile);
        bookMapper.save(requestedBook);
        System.err.println("Delete Book Request for book id: " + bookId);
    
    }

}