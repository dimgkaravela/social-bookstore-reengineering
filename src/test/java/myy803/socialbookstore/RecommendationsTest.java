package myy803.socialbookstore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.datamodel.recomstrategies.*;
import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.mappers.UserProfileMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.transaction.Transactional;

import java.util.Arrays;
import java.util.List;

@SpringBootTest
class RecommendationsTest {

    @Autowired
    private RecommendationsFactory recommendationsFactory;

    @MockBean
    private UserProfileMapper userProfileMapper;

   
    @Test
    void testFavouriteCategoriesStrategy() {
        System.out.println("Running testFavouriteCategoriesStrategy...");

        String username = "testUser";
        UserProfile mockUserProfile = mock(UserProfile.class);
        BookDTO book1 = new BookDTO(1, "Category Book 1", "Author A", "Fiction");
        BookDTO book2 = new BookDTO(2, "Category Book 2", "Author B", "Science Fiction");

        when(userProfileMapper.findByUsername(username)).thenReturn(mockUserProfile);
        when(mockUserProfile.getBooksOfFavouriteCategories()).thenReturn(Arrays.asList(book1, book2));

        RecommendationsStrategy strategy = recommendationsFactory.create("Favourite Categories");

        List<BookDTO> recommendedBooks = strategy.recommend(username);

        System.out.println("Recommended books: " + recommendedBooks);

        assertEquals(2, recommendedBooks.size());
        assertEquals("Category Book 1", recommendedBooks.get(0).getTitle());
        assertEquals("Category Book 2", recommendedBooks.get(1).getTitle());

        verify(userProfileMapper, times(1)).findByUsername(username);
        verify(mockUserProfile, times(1)).getBooksOfFavouriteCategories();

        System.out.println("testFavouriteCategoriesStrategy passed.");
    }

    @Test
    void testFavouriteAuthorsStrategy() {
        System.out.println("Running testFavouriteAuthorsStrategy...");

        String username = "testUser";
        UserProfile mockUserProfile = mock(UserProfile.class);
        BookDTO book1 = new BookDTO(3, "Author Book 1", "Author C", "Romance");
        BookDTO book2 = new BookDTO(4, "Author Book 2", "Author D", "Mystery");

        when(userProfileMapper.findByUsername(username)).thenReturn(mockUserProfile);
        when(mockUserProfile.getBooksFromFavouriteAuthors()).thenReturn(Arrays.asList(book1, book2));

        RecommendationsStrategy strategy = recommendationsFactory.create("Favourite Authors");

        List<BookDTO> recommendedBooks = strategy.recommend(username);

        System.out.println("Recommended books: " + recommendedBooks);

        assertEquals(2, recommendedBooks.size());
        assertEquals("Author Book 1", recommendedBooks.get(0).getTitle());
        assertEquals("Author Book 2", recommendedBooks.get(1).getTitle());

        verify(userProfileMapper, times(1)).findByUsername(username);
        verify(mockUserProfile, times(1)).getBooksFromFavouriteAuthors();

        System.out.println("testFavouriteAuthorsStrategy passed.");
    }

    @Transactional
    @Test
    void testFavouriteCategoriesAndAuthorsStrategy() {
        System.out.println("Running testFavouriteCategoriesAndAuthorsStrategy...");

        String username = "testUser";
        UserProfile mockUserProfile = mock(UserProfile.class);
        BookDTO book1 = new BookDTO(5, "Category Book 3", "Author E", "Drama");
        BookDTO book2 = new BookDTO(6, "Author Book 4", "Author F", "Thriller");

        when(userProfileMapper.findByUsername(username)).thenReturn(mockUserProfile);
        when(mockUserProfile.getBooksFromFavouriteAuthors()).thenReturn(List.of(book2));
        when(mockUserProfile.getBooksOfFavouriteCategories()).thenReturn(List.of(book1));

        RecommendationsStrategy strategy = recommendationsFactory.create("Both");

        System.out.println("User Profile fetched: " + mockUserProfile);
        System.out.println("Books from Favourite Authors: " + mockUserProfile.getBooksFromFavouriteAuthors());
        System.out.println("Books from Favourite Categories: " + mockUserProfile.getBooksOfFavouriteCategories());

        List<BookDTO> recommendedBooks = strategy.recommend(username);

        System.out.println("Recommended books: " + recommendedBooks);

        System.out.println("Expected books: Category Book 3, Author Book 4");
        System.out.println("Actual recommended books: " + recommendedBooks);

        assertEquals(2, recommendedBooks.size(), "The size of the recommended books list does not match.");
        assertEquals(book1.getTitle(), recommendedBooks.get(0).getTitle(), "First book should be from favourite categories.");
        assertEquals(book2.getTitle(), recommendedBooks.get(1).getTitle(), "Second book should be from favourite authors.");

        System.out.println("testFavouriteCategoriesAndAuthorsStrategy passed.");
    }

}
