package myy803.socialbookstore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.datamodel.BookCategory;
import myy803.socialbookstore.datamodel.searchstrategies.CategoryAndTitleSearchStrategy;
import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.formsdata.SearchDTO;
import myy803.socialbookstore.mappers.BookMapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class CategoryAndTitleSearchStrategyTest {

    @InjectMocks
    private CategoryAndTitleSearchStrategy categoryAndTitleSearchStrategy;

    @Mock
    private BookMapper bookMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSearchByCategoryAndTitle() {
        System.out.println("Starting testSearchByCategoryAndTitle...");

        SearchDTO searchDTO = new SearchDTO();
        searchDTO.setTitle("Harry Potter");
        searchDTO.setAuthors(""); // No authors provided
        searchDTO.setSelectedStrategy("Category and Title");
        searchDTO.setSearchStrategies(new ArrayList<>());
        searchDTO.setCategory("Fantasy"); // Adding category for testing

        System.out.println("SearchDTO setup: " + searchDTO);

        BookCategory fantasyCategory = new BookCategory();
        fantasyCategory.setName("Fantasy");

        List<Book> mockedBooks = new ArrayList<>();
        Book book1 = new Book("Harry Potter and the Philosopher's Stone");
        book1.setCategory(fantasyCategory);
        mockedBooks.add(book1);

        Book book2 = new Book("Harry Potter and the Chamber of Secrets");
        book2.setCategory(fantasyCategory);
        mockedBooks.add(book2);

        System.out.println("Mocked books setup: " + mockedBooks);

        when(bookMapper.findByCategoryAndTitle("Fantasy", "Harry Potter")).thenReturn(mockedBooks);

        List<BookDTO> result = categoryAndTitleSearchStrategy.search(searchDTO, bookMapper);

        System.out.println("Search results: " + result);

        assertEquals(2, result.size());
        assertEquals("Harry Potter and the Philosopher's Stone", result.get(0).getTitle());
        assertEquals("Fantasy", result.get(0).getCategory());
        assertEquals("Harry Potter and the Chamber of Secrets", result.get(1).getTitle());
        assertEquals("Fantasy", result.get(1).getCategory());

        verify(bookMapper, times(1)).findByCategoryAndTitle("Fantasy", "Harry Potter");

        System.out.println("testSearchByCategoryAndTitle passed.");
    }

    @Test
    void testNoResultsFound() {
        System.out.println("Starting testNoResultsFound...");

        SearchDTO searchDTO = new SearchDTO();
        searchDTO.setTitle("Nonexistent Title");
        searchDTO.setAuthors("");
        searchDTO.setSelectedStrategy("Category and Title");
        searchDTO.setCategory("Fantasy"); 

        System.out.println("SearchDTO setup: " + searchDTO);

        when(bookMapper.findByCategoryAndTitle("Fantasy", "Nonexistent Title")).thenReturn(new ArrayList<>());

        List<BookDTO> result = categoryAndTitleSearchStrategy.search(searchDTO, bookMapper);

        System.out.println("Search results: " + result);

        assertEquals(0, result.size());

        verify(bookMapper, times(1)).findByCategoryAndTitle("Fantasy", "Nonexistent Title");

        System.out.println("testNoResultsFound passed.");
    }
}
