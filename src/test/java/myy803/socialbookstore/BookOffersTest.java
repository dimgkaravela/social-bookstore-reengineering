package myy803.socialbookstore;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.mappers.BookMapper;
import myy803.socialbookstore.mappers.UserProfileMapper;
import myy803.socialbookstore.services.BookOfferService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.List;
import java.util.Optional;
@SpringBootTest
class BookOffersTest {

    @Autowired
    private BookOfferService bookOfferService;

    @MockBean
    private UserProfileMapper userProfileMapper;

    @MockBean
    private BookMapper bookMapper; 

    @Test
    void testAddAndDeleteBookOffer() {
    	
    	System.out.println("Starting testAddAndDeleteBookOffer...");

        String username = "testUser";
        int bookId = 123;
        System.out.println("Setting up mocks for UserProfile and Book...");
        UserProfile mockUserProfile = new UserProfile();
        mockUserProfile.setUsername(username);
        when(userProfileMapper.findById(username)).thenReturn(Optional.of(mockUserProfile));

        Book mockBook = new Book();
        mockBook.setOfferId(bookId);
        when(bookMapper.findById(bookId)).thenReturn(Optional.of(mockBook));

        BookDTO bookDTO = new BookDTO();
        bookDTO.setTitle("Test Book");
        bookDTO.setAuthors("John Doe");
        bookDTO.setCategory("Fantasy");

        System.out.println("Calling saveBookOffer...");
        bookOfferService.saveBookOffer(username, bookDTO);

        System.out.println("Book added: Title = " + bookDTO.getTitle() + ", Authors = " + bookDTO.getAuthors() + ", Category = " + bookDTO.getCategory());
        
        verify(userProfileMapper, times(1)).findById(username);
        verify(userProfileMapper, times(1)).save(any(UserProfile.class));

        System.out.println("Calling deleteBookOffer...");
        bookOfferService.deleteBookOffer(bookId);

        System.out.println("Book deleted: ID = " + bookId);
        
        verify(bookMapper, times(1)).findById(bookId);
        verify(bookMapper, times(1)).deleteById(bookId); 
        System.out.println("testAddAndDeleteBookOffer completed successfully.");
    }

    @Test
    void testListBookOffers() {
    	System.out.println("Starting testListBookOffers...");

        String username = "testUser";
        System.out.println("Setting up mock for UserProfile...");
        UserProfile mockUserProfile = new UserProfile();
        mockUserProfile.setUsername(username);
        when(userProfileMapper.findById(username)).thenReturn(Optional.of(mockUserProfile));

        System.out.println("Calling getBookOffersForUser...");
        List<BookDTO> bookOffers = bookOfferService.getBookOffersForUser(username);

        System.out.println("Book offers retrieved for user: " + username);
        for (BookDTO book : bookOffers) {
            System.out.println(" - Book: Title = " + book.getTitle() + ", Authors = " + book.getAuthors() + ", Category = " + book.getCategory());
        }
        
        assertNotNull(bookOffers);
        verify(userProfileMapper, times(1)).findById(username);
        System.out.println("testListBookOffers completed successfully.");
    }
}
