package com.fruit.promotion.service.impl;

import com.fruit.promotion.service.PromotionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PromotionServiceImpl implements PromotionService {
    @Override
    public void healthCheck() { log.debug("fruit-promotion healthCheck ok"); }
}
