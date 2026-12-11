package com.fruit.payment.service.impl;

import com.fruit.payment.service.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PaymentServiceImpl implements PaymentService {
    @Override
    public void healthCheck() { log.debug("fruit-payment healthCheck ok"); }
}
