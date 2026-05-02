package myy803.socialbookstore.services;

import java.util.List;

import myy803.socialbookstore.datamodel.BookCategory;
import myy803.socialbookstore.formsdata.UserProfileDTO;

public interface UserProfileService {
    UserProfileDTO getUserProfile(String username);
    void saveUserProfile(UserProfileDTO userProfileDto);
    List<BookCategory> getAllBookCategories();
}
