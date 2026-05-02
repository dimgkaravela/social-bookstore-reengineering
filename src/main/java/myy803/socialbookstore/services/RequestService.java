package myy803.socialbookstore.services;

import java.util.List;

import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.formsdata.UserProfileDTO;

public interface RequestService {
	void requestBook(int bookId);
	List<BookDTO> getUserBookRequests();
	List<UserProfileDTO> getRequestingUsersForBook(int bookId);
    void acceptRequest(String username, int bookId);
    void deleteBookRequest(int bookId);
}
