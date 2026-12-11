package com.fruit.payment.event;

import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RocketMQMessageListener(
    topic = "FRUIT_CREATED",
    consumerGroup = "fruit-payment-group"
)
public class PaymentEventConsumer implements RocketMQListener<String> {
    @Override
    public void onMessage(String message) {
        log.info("[Consumer fruit-payment] received: {}", message);
    }
}
