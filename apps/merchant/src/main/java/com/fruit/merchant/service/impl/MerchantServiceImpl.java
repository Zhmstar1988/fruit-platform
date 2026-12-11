package com.fruit.merchant.service.impl;

import com.fruit.merchant.service.MerchantService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class MerchantServiceImpl implements MerchantService {
    @Override
    public void healthCheck() { log.debug("fruit-merchant healthCheck ok"); }
}
