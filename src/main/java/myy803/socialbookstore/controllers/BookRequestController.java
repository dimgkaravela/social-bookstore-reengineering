package myy803.socialbookstore.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.formsdata.UserProfileDTO;
import myy803.socialbookstore.services.RequestService;

@Controller
public class BookRequestController {
	
    @Autowired
    private RequestService bookRequestService;

    @RequestMapping("/user/request_book")
    public String request(@RequestParam("selected_book_id") int bookId, Model model) { 	
        bookRequestService.requestBook(bookId);
        
        return "redirect:/user/dashboard";
    }

    @RequestMapping("/user/requests")
    public String showUserBookRequests(Model model) {
        List<BookDTO> requests = bookRequestService.getUserBookRequests();
        model.addAttribute("requests", requests);
        
        return "/user/book_requests";
    }

    @RequestMapping("/user/book_requesting_users")
    public String showRequestingUsersForBookOffer(@RequestParam("selected_offer_id") int bookId, Model model) {
        List<UserProfileDTO> requestingUsers = bookRequestService.getRequestingUsersForBook(bookId);
        model.addAttribute("requesting_users", requestingUsers);
        model.addAttribute("book_id", bookId);
        
        return "/user/requesting_users";
    }
    
    @RequestMapping("/user/accept_request")
    public String acceptRequest(@RequestParam("selected_user") String username, @RequestParam("book_id") int bookId, RedirectAttributes redirectAttributes) {
    	bookRequestService.acceptRequest(username, bookId);
    	
    	return "redirect:/user/dashboard";
    }
    
    @RequestMapping("/user/delete_book_request")
    public String deleteBookRequest(@RequestParam("selected_request_id") int bookId, Model model) {
    	bookRequestService.deleteBookRequest(bookId);
    	
    	return "redirect:/user/dashboard";
    }
    

}