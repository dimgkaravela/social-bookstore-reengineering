package myy803.socialbookstore.datamodel;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import jakarta.persistence.*;
import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.formsdata.UserProfileDTO;

@Entity
@Table(name = "user_profiles")
public class UserProfile {

    @Id
    @Column(name = "username")
    private String username;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "age")
    private int age;

    
    @ManyToMany(fetch = FetchType.EAGER,
            cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.REMOVE})
    @JoinTable(
            name = "profiles_authors",
            joinColumns = @JoinColumn(name = "user_profile_id", referencedColumnName = "username"),
            inverseJoinColumns = @JoinColumn(name = "book_author_id", referencedColumnName = "author_id")
    )
    
    
    private Set<BookAuthor> favouriteBookAuthors = new HashSet<>();

    @ManyToMany(fetch = FetchType.EAGER,
            cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.REMOVE})
    @JoinTable(
            name = "profiles_categories",
            joinColumns = @JoinColumn(name = "user_profile_id", referencedColumnName = "username"),
            inverseJoinColumns = @JoinColumn(name = "book_category_id", referencedColumnName = "category_id")
    )
    
  
    private Set<BookCategory> favouriteBookCategories = new HashSet<>();

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "profile_username")
    private List<Book> bookOffers = new ArrayList<>();

    @ManyToMany(mappedBy = "requestingUsers")
    private List<Book> requestedBooks = new ArrayList<>();

	
	public UserProfile() { 
		// Default constructor }
	}
	 
    public UserProfile(String username, String fullName, int age,
                       Set<BookAuthor> favouriteBookAuthors,
                       Set<BookCategory> favouriteBookCategories,
                       List<Book> bookOffers) {
        this.username = username;
        this.fullName = fullName;
        this.age = age;
        this.favouriteBookAuthors = favouriteBookAuthors;
        this.favouriteBookCategories = favouriteBookCategories;
        this.bookOffers = bookOffers;
    }

    // Getters and Setters

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    

   
    public Set<BookAuthor> getFavouriteBookAuthors() {
        return favouriteBookAuthors;
    }

  
    public void setFavouriteBookAuthors(Set<BookAuthor> favouriteBookAuthors) {
        this.favouriteBookAuthors = favouriteBookAuthors;
    }

    public Set<BookCategory> getFavouriteBookCategories() {
        return favouriteBookCategories;
    }

  
    public void setFavouriteBookCategories(Set<BookCategory> favouriteBookCategories) {
        this.favouriteBookCategories = favouriteBookCategories;
    }

    public List<Book> getBookOffers() {
        return bookOffers;
    }

    public void setBookOffers(List<Book> bookOffers) {
        this.bookOffers = bookOffers;
    }

    
    public List<Book> getRequestedBooks() {
        return requestedBooks;
    }

    public void setRequestedBooks(List<Book> requestedBooks) {
        this.requestedBooks = requestedBooks;
    }


    public void addBookAuthor(BookAuthor bookAuthor) {
        this.favouriteBookAuthors.add(bookAuthor);
    }

    public void addBookCategory(BookCategory bookCategory) {
        this.favouriteBookCategories.add(bookCategory);
    }

    public void addBookOffer(Book bookOffer) {
        this.bookOffers.add(bookOffer);
    }

    public List<BookDTO> buildBookOffersDtos() {
        List<BookDTO> bookOffersDtos = new ArrayList<>();
        for (Book bookOffer : bookOffers) {
            bookOffersDtos.add(bookOffer.buildDto());
        }
        return bookOffersDtos;
    }

    public List<BookDTO> buildBookRequestsDtos() {
        List<BookDTO> bookRequestsDtos = new ArrayList<>();
        for (Book bookRequest : requestedBooks) {
            bookRequestsDtos.add(bookRequest.buildDto());
        }
        return bookRequestsDtos;
    }

    public UserProfileDTO buildProfileDto() {
        String favoriteAuthors = String.join(", ",
                favouriteBookAuthors.stream().map(BookAuthor::getName).toList());
        String[] favoriteCategories = favouriteBookCategories.stream().map(BookCategory::getName).toArray(String[]::new);

        return new UserProfileDTO(username, fullName, age, favoriteAuthors, favoriteCategories);
    }

    public List<BookDTO> getBooksOfFavouriteCategories() {
        List<BookDTO> bookDtos = new ArrayList<>();
        for (BookCategory category : favouriteBookCategories) {
            for (Book book : category.getBookOffers()) {
                bookDtos.add(book.buildDto());
            }
        }
        return bookDtos;
    }

    public List<BookDTO> getBooksFromFavouriteAuthors() {
        List<BookDTO> bookDtos = new ArrayList<>();
        for (BookAuthor author : favouriteBookAuthors) {
            for (Book book : author.getBooks()) {
                bookDtos.add(book.buildDto());
            }
        }
        return bookDtos;
    }

    public void clear() {
        favouriteBookAuthors.clear();
        favouriteBookCategories.clear();
    }
}
