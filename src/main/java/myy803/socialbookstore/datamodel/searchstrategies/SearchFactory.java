package myy803.socialbookstore.datamodel.searchstrategies;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SearchFactory {

    @Autowired
    private ExactSearchStrategy exactSearchStrategy;

    @Autowired
    private ApproximateSearchStrategy approximateSearchStrategy;

    @Autowired
    private CategoryAndTitleSearchStrategy categoryAndTitleSearchStrategy;

    public SearchStrategy create(String searchStrategy) {
        switch (searchStrategy) {
            case "Exact":
                return exactSearchStrategy;
            case "Approximate":
                return approximateSearchStrategy;
            case "Category and Title":
                return categoryAndTitleSearchStrategy;
            default:
                throw new IllegalArgumentException("Unknown search strategy: " + searchStrategy);
        }
    }
}
