package myy803.socialbookstore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.datamodel.BookCategory;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.datamodel.recomstrategies.MostRequestedBooksStrategy;
import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.mappers.BookMapper;
import myy803.socialbookstore.mappers.UserProfileMapper;
import myy803.socialbookstore.services.RequestService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.List;

@SpringBootTest
public class MostRequestedBooksStrategyTest {

    @Autowired
    private MostRequestedBooksStrategy mostRequestedBooksStrategy;

    @MockBean
    private BookMapper bookMapper;

    @MockBean
    private UserProfileMapper userProfileMapper;
    
    @MockBean
    private RequestService requestService;

    @Test
    void testMostRequestedBooksStrategy() {
        
        System.out.println("Setting up testMostRequestedBooksStrategy...");

        // Create mock BookCategory
        BookCategory category1 = new BookCategory();
        category1.setName("Fiction");

        BookCategory category2 = new BookCategory();
        category2.setName("Science");

        // Create mock books
        Book book1 = new Book("Book 1");
        book1.setCategory(category1);

        Book book2 = new Book("Book 2");
        book2.setCategory(category2);

        Book book3 = new Book("Book 3");
        book3.setCategory(category1);

        // Simulate requests
        UserProfile user1 = new UserProfile();
        user1.setUsername("User1");

        UserProfile user2 = new UserProfile();
        user2.setUsername("User2");

        UserProfile user3 = new UserProfile();
        user3.setUsername("User3");

        // Add requests to books
        book1.setRequestingUsers(List.of(user1, user2, user3)); // 3 requests
        book2.setRequestingUsers(List.of(user1, user2));        // 2 requests
        book3.setRequestingUsers(List.of(user1));               // 1 request

        System.out.println("Book 1: " + book1 + ", Category: " + book1.getCategory().getName());
        System.out.println("Book 2: " + book2 + ", Category: " + book2.getCategory().getName());
        System.out.println("Book 3: " + book3 + ", Category: " + book3.getCategory().getName());

        when(bookMapper.findAll()).thenReturn(List.of(book1, book2, book3));

        List<BookDTO> recommendedBooks = mostRequestedBooksStrategy.recommend("testUser");

        System.out.println("Recommended books: " + recommendedBooks);

        assertEquals(3, recommendedBooks.size(), "All books with requests should be recommended.");
        assertEquals("Book 1", recommendedBooks.get(0).getTitle(), "The most requested book should be first.");
        assertEquals("Book 2", recommendedBooks.get(1).getTitle(), "The second most requested book should be second.");
        assertEquals("Book 3", recommendedBooks.get(2).getTitle(), "The least requested book should be last.");
    }
}
