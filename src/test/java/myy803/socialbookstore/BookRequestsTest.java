package myy803.socialbookstore;


import static org.mockito.Mockito.*;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.mappers.BookMapper;
import myy803.socialbookstore.mappers.UserProfileMapper;
import myy803.socialbookstore.services.RequestService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Optional;
import java.util.ArrayList;

@SpringBootTest
public class BookRequestsTest {

    @Autowired
    private RequestService requestService;

    @MockBean
    private BookMapper bookMapper;

    @MockBean
    private UserProfileMapper userProfileMapper;

    @Test
    void testRequestBook() {
        
        String username = "testUser";
        int bookId = 123;

        // Mock SecurityContext
        Authentication authentication = mock(Authentication.class);
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getName()).thenReturn(username);
        when(authentication.isAuthenticated()).thenReturn(true);
        SecurityContextHolder.setContext(securityContext);

        // Mock UserProfile
        UserProfile mockUserProfile = new UserProfile();
        mockUserProfile.setUsername(username);
        when(userProfileMapper.findById(username)).thenReturn(Optional.of(mockUserProfile));

        // Mock Book
        Book mockBook = new Book();
        mockBook.setOfferId(bookId);
        mockBook.setRequestingUsers(new ArrayList<>()); // Initialize the list
        when(bookMapper.findById(bookId)).thenReturn(Optional.of(mockBook));

        System.out.println("Requesting book with ID: " + bookId);
        requestService.requestBook(bookId);

        
        System.out.println("Requesting Users after requestBook: " + mockBook.getRequestingUsers());

        
        verify(userProfileMapper, times(1)).findById(username);
        verify(bookMapper, times(1)).findById(bookId);
        verify(bookMapper, times(1)).save(mockBook);
        System.out.println("testRequestBook completed successfully.");
    }

    @Test
    void testAcceptRequest() {
    	
    	String offerOwnerUsername = "offerOwner";
        String requestingUserUsername = "requestingUser";
   	    int bookId = 123;
   	    
   	    Authentication authentication = mock(Authentication.class);
   	    SecurityContext securityContext = mock(SecurityContext.class);
   	    when(securityContext.getAuthentication()).thenReturn(authentication);
   	    when(authentication.getName()).thenReturn(offerOwnerUsername);
   	    when(authentication.isAuthenticated()).thenReturn(true);
   	    SecurityContextHolder.setContext(securityContext);

   	    UserProfile offerOwnerProfile = new UserProfile();
   	    offerOwnerProfile.setUsername(offerOwnerUsername);
   	    when(userProfileMapper.findById(offerOwnerUsername)).thenReturn(Optional.of(offerOwnerProfile));

        UserProfile requestingUserProfile = new UserProfile();
        requestingUserProfile.setUsername(requestingUserUsername);
        requestingUserProfile.setRequestedBooks(new ArrayList<>());

   	    Book mockBook = new Book();
   	    mockBook.setOfferId(bookId);
   	    mockBook.setRequestingUsers(new ArrayList<>());
   	    mockBook.getRequestingUsers().add(requestingUserProfile);
   	    requestingUserProfile.getRequestedBooks().add(mockBook);

   	    when(bookMapper.findById(bookId)).thenReturn(Optional.of(mockBook));
   	    when(userProfileMapper.findById(requestingUserUsername)).thenReturn(Optional.of(requestingUserProfile));

   	   
   	    requestService.acceptRequest(requestingUserUsername, bookId);

   	    verify(userProfileMapper, times(1)).save(requestingUserProfile);
   	    verify(bookMapper, times(1)).delete(mockBook);

   	 System.out.println("User " + requestingUserUsername + " has been accepted for book id: " + bookId);
     System.out.println("Requesting Users after acceptRequest: " + mockBook.getRequestingUsers());
     System.out.println("Requested Books for user after acceptRequest: " + requestingUserProfile.getRequestedBooks());
   	}



    @Test
    void testDeleteBookRequest() {
        
        String username = "testUser";
        int bookId = 123;

        // Mock SecurityContext
        Authentication authentication = mock(Authentication.class);
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getName()).thenReturn(username);
        when(authentication.isAuthenticated()).thenReturn(true);
        SecurityContextHolder.setContext(securityContext);

        // Mock UserProfile
        UserProfile mockUserProfile = new UserProfile();
        mockUserProfile.setUsername(username);
        when(userProfileMapper.findById(username)).thenReturn(Optional.of(mockUserProfile));

        // Mock Book
        Book mockBook = new Book();
        mockBook.setOfferId(bookId);
        mockBook.setRequestingUsers(new ArrayList<>()); 
        when(bookMapper.findById(bookId)).thenReturn(Optional.of(mockBook));

        System.out.println("Requesting Users before deleteBookRequest: " + mockBook.getRequestingUsers());

        System.out.println("Deleting book request for book ID: " + bookId);
        requestService.deleteBookRequest(bookId);

        System.out.println("Requesting Users after deleteBookRequest: " + mockBook.getRequestingUsers());
     
        verify(userProfileMapper, times(1)).findById(username);
        verify(bookMapper, times(1)).findById(bookId);
        verify(userProfileMapper, times(1)).save(mockUserProfile);
        verify(bookMapper, times(1)).save(mockBook);
        System.out.println("testDeleteBookRequest completed successfully.");
    }
}
