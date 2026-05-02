package myy803.socialbookstore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import myy803.socialbookstore.formsdata.UserProfileDTO;
import myy803.socialbookstore.services.UserProfileService;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.mappers.UserProfileMapper;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

@SpringBootTest
class UserProfileTest {

    @Autowired
    private UserProfileService userProfileService;

    @MockBean
    private UserProfileMapper userProfileMapper;

    @Test
    void testGetUserProfileReturnsExistingProfile() {
        String username = "testUser";
        UserProfile mockUserProfile = new UserProfile();
        mockUserProfile.setUsername(username);
        mockUserProfile.setFullName("John Doe");
        when(userProfileMapper.findById(username)).thenReturn(Optional.of(mockUserProfile));

        UserProfileDTO result = userProfileService.getUserProfile(username);
        System.out.println("Profile results: " + result);
        
        assertEquals("testUser", result.getUsername());
        assertEquals("John Doe", result.getFullName());
        verify(userProfileMapper, times(1)).findById(username);
    }

    @Test
    void testGetUserProfileReturnsEmptyProfileForNonExistingUser() {
        String username = "nonExistingUser";
        when(userProfileMapper.findById(username)).thenReturn(Optional.empty());

        UserProfileDTO result = userProfileService.getUserProfile(username);
        System.out.println("Profile results: " + result);
        
        assertEquals(username, result.getUsername());
        assertEquals(null, result.getFullName());
        verify(userProfileMapper, times(1)).findById(username);
    }
}
