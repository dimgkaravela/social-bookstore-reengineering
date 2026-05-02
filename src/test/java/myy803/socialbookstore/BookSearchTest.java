package myy803.socialbookstore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.datamodel.searchstrategies.ExactSearchStrategy;
import myy803.socialbookstore.datamodel.searchstrategies.ApproximateSearchStrategy;
import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.formsdata.SearchDTO;
import myy803.socialbookstore.mappers.BookMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Arrays;
import java.util.List;

@SpringBootTest
class BookSearchTest {

    @Autowired
    private ExactSearchStrategy exactSearchStrategy;

    @Autowired
    private ApproximateSearchStrategy approximateSearchStrategy;

    @MockBean
    private BookMapper bookMapper;

    @Test
    void testExactSearch() {
        System.out.println("Running testExactSearch");

        SearchDTO searchDTO = new SearchDTO();
        searchDTO.setTitle("Exact Book");
        searchDTO.setAuthors("John Doe");

        Book book = mock(Book.class); 
        when(book.getTitle()).thenReturn("Exact Book");
        when(book.buildDto()).thenReturn(new BookDTO(1, "Exact Book", "John Doe", "Fiction"));
        when(book.writtenBy("John Doe")).thenReturn(true);
        
        when(bookMapper.findByTitle("Exact Book")).thenReturn(List.of(book));

        List<BookDTO> result = exactSearchStrategy.search(searchDTO, bookMapper);

        System.out.println("Search results: " + result);
        
        assertEquals(1, result.size());
        assertEquals("Exact Book", result.get(0).getTitle());
        assertEquals("John Doe", result.get(0).getAuthors());

        verify(bookMapper, times(1)).findByTitle("Exact Book");

        System.out.println("testExactSearch passed");
    }

    @Test
    void testApproximateSearch() {
        System.out.println("Running testApproximateSearch");

        SearchDTO searchDTO = new SearchDTO();
        searchDTO.setTitle("Book");
        searchDTO.setAuthors("John");

        Book book1 = mock(Book.class); // Mock the Book object
        when(book1.getTitle()).thenReturn("Book One");
        when(book1.buildDto()).thenReturn(new BookDTO(1, "Book One", "John Doe", "Fiction"));
        when(book1.authorsListIncludes("John")).thenReturn(true);

        Book book2 = mock(Book.class);
        when(book2.getTitle()).thenReturn("Another Book");
        when(book2.buildDto()).thenReturn(new BookDTO(2, "Another Book", "Jane Doe", "Mystery"));
        when(book2.authorsListIncludes("John")).thenReturn(false);
        
        when(bookMapper.findByTitleContaining("Book")).thenReturn(Arrays.asList(book1, book2));

        List<BookDTO> result = approximateSearchStrategy.search(searchDTO, bookMapper);

        System.out.println("Search results: " + result);

        assertEquals(1, result.size());
        assertEquals("Book One", result.get(0).getTitle());
        assertEquals("John Doe", result.get(0).getAuthors());

        verify(bookMapper, times(1)).findByTitleContaining("Book");

        System.out.println("testApproximateSearch passed");
    }
}
