package com.fruit.gateway.service.impl;

import com.fruit.gateway.service.GatewayService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class GatewayServiceImpl implements GatewayService {
    @Override
    public void healthCheck() { log.debug("fruit-gateway healthCheck ok"); }
}
