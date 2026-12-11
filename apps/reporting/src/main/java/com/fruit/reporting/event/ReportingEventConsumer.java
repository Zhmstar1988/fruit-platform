package com.fruit.reporting.event;

import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RocketMQMessageListener(
    topic = "FRUIT_CREATED",
    consumerGroup = "fruit-reporting-group"
)
public class ReportingEventConsumer implements RocketMQListener<String> {
    @Override
    public void onMessage(String message) {
        log.info("[Consumer fruit-reporting] received: {}", message);
    }
}
