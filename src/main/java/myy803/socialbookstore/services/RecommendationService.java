package myy803.socialbookstore.services;

import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.formsdata.RecommendationsDTO;

import java.util.List;

public interface RecommendationService {
    List<BookDTO> getRecommendations(String username, RecommendationsDTO recommendationsDto);
}

