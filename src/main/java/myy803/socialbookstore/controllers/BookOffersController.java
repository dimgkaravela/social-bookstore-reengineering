package myy803.socialbookstore.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.services.BookOfferService;

@Controller
public class BookOffersController {

    @Autowired
    private BookOfferService bookOfferService;
    
    
    @RequestMapping("/user/offers")
    public String listBookOffers(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        model.addAttribute("offers", bookOfferService.getBookOffersForUser(username));

        return "user/offers";
    }

    @RequestMapping("/user/show_offer_form")
    public String showOfferForm(Model model) {
        model.addAttribute("categories", bookOfferService.getAllBookCategories());
        model.addAttribute("offer", new BookDTO());

        return "user/offer-form";
    }

    @RequestMapping("/user/save_offer")
    public String saveOffer(@ModelAttribute("offer") BookDTO bookOfferDto,  Model model) {
        
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        // Validate the book author field (null/empty and invalid names)
        if (bookOfferDto.getAuthors() == null || 
        	    !bookOfferDto.getAuthors().matches("^(?:[a-zA-Z\\s\\.'-]+(?:,\\s?|\\sand\\s)?)+$")) {
        	    model.addAttribute("error", "Invalid author name. Author name cannot be empty and must contain only letters, spaces, dots, hyphens, and apostrophes.");
        	    model.addAttribute("categories", bookOfferService.getAllBookCategories());
        	    model.addAttribute("offer", bookOfferDto);
        	    return "user/offer-form";
        	}

        // Validate the book title field (null/empty and invalid titles)
        if (bookOfferDto.getTitle() == null || !bookOfferDto.getTitle().matches("^[a-zA-Z0-9\\s\\.,:;!?\\-()\"'&/]+$")) {
            model.addAttribute("error", "Invalid book title. Title cannot be empty and must contain only letters, numbers, spaces, and common punctuation (.,:;!?\"'&-/).");
            model.addAttribute("categories", bookOfferService.getAllBookCategories());
            model.addAttribute("offer", bookOfferDto);
            return "user/offer-form";
        }
        bookOfferService.saveBookOffer(username, bookOfferDto);
        
        return "redirect:/user/offers";
    }

    @RequestMapping("/user/delete_book_offer")
    public String deleteBookOffer(@RequestParam("selected_offer_id") int bookId, RedirectAttributes redirectAttributes) {
        bookOfferService.deleteBookOffer(bookId);
        
        return "redirect:/user/dashboard";
    }
}
