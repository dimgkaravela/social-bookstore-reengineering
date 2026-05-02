package myy803.socialbookstore.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.formsdata.SearchDTO;
import myy803.socialbookstore.services.SearchService;

@Controller
public class BookSearchController {
	
	@Autowired
    private SearchService searchService;

    @RequestMapping("/user/search")
    public String showSearchForm(Model model) {
    	SearchDTO searchDto = new SearchDTO();
        model.addAttribute("searchDto", searchDto);
        
        return "user/search_form";
    }

    @RequestMapping("/user/search_offer")
    public String search(@ModelAttribute("searchDto") SearchDTO searchDto, Model model) {
        List<BookDTO> bookDtos = searchService.searchBooks(searchDto);
        model.addAttribute("books", bookDtos);
        
        return "user/search_results";
    }
}