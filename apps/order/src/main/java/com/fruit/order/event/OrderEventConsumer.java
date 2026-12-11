package com.fruit.order.event;

import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RocketMQMessageListener(
    topic = "FRUIT_CREATED",
    consumerGroup = "fruit-order-group"
)
public class OrderEventConsumer implements RocketMQListener<String> {
    @Override
    public void onMessage(String message) {
        log.info("[Consumer fruit-order] received: {}", message);
    }
}
