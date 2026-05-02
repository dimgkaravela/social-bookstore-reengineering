package myy803.socialbookstore.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.socialbookstore.datamodel.searchstrategies.SearchFactory;
import myy803.socialbookstore.datamodel.searchstrategies.SearchStrategy;
import myy803.socialbookstore.formsdata.BookDTO;
import myy803.socialbookstore.formsdata.SearchDTO;
import myy803.socialbookstore.mappers.BookMapper;

@Service
public class SearchServiceImpl implements SearchService {

    @Autowired
    private SearchFactory searchFactory;

    @Autowired
    private BookMapper bookMapper;

    @Override
    public List<BookDTO> searchBooks(SearchDTO searchDto) {
        SearchStrategy searchStrategy = searchFactory.create(searchDto.getSelectedStrategy());
        return searchStrategy.search(searchDto, bookMapper);
    }
}
