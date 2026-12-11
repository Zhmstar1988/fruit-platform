package com.fruit.order.service.impl;

import com.fruit.order.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {
    @Override
    public void healthCheck() { log.debug("fruit-order healthCheck ok"); }
}
