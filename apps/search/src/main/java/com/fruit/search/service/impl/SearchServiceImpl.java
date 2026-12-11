package com.fruit.search.service.impl;

import com.fruit.search.service.SearchService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class SearchServiceImpl implements SearchService {
    @Override
    public void healthCheck() { log.debug("fruit-search healthCheck ok"); }
}
