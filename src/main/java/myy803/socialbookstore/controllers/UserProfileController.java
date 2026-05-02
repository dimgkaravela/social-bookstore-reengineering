package myy803.socialbookstore.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import myy803.socialbookstore.formsdata.UserProfileDTO;
import myy803.socialbookstore.services.UserProfileService;

@Controller
public class UserProfileController {

    @Autowired
    private UserProfileService userProfileService;
    
    @RequestMapping("/user/profile")
    public String retrieveProfile(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        System.err.println("Logged use: " + username);
        
        UserProfileDTO userProfileDto = userProfileService.getUserProfile(username);
        model.addAttribute("profile", userProfileDto);
        model.addAttribute("categories", userProfileService.getAllBookCategories());
        
        return "user/profile";
    }

    @RequestMapping("/user/save_profile")
    public String saveProfile(@ModelAttribute("profile") UserProfileDTO userProfileDto) {
    	System.err.println(userProfileDto.toString());
        userProfileService.saveUserProfile(userProfileDto);

        return "user/dashboard";
    }
    
   

}
