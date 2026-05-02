package myy803.socialbookstore.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;

import org.springframework.web.bind.annotation.RequestMapping;

import myy803.socialbookstore.formsdata.RecommendationsDTO;
import myy803.socialbookstore.services.RecommendationService;

@Controller
public class BookRecommendationsController {

	@Autowired
    private RecommendationService recommendationService;	
	
	@RequestMapping("/user/recom")
    public String showRecommendationsForm(Model model) {
		RecommendationsDTO recomDto = new RecommendationsDTO();
        model.addAttribute("recomDto", recomDto);
        
        return "user/recommendation_form";
    }

    @RequestMapping("/user/recommend_offers")
    public String recommend(@ModelAttribute("recomDto") RecommendationsDTO recomDto, Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        model.addAttribute("books", recommendationService.getRecommendations(username, recomDto));
        
        return "user/search_results";
    }
}
