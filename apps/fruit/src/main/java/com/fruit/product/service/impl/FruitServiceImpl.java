package com.fruit.product.service.impl;

import com.fruit.product.service.FruitService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class FruitServiceImpl implements FruitService {
    @Override
    public void healthCheck() { log.debug("fruit-fruit healthCheck ok"); }
}
