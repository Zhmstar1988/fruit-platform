package com.fruit.reporting.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReportingEventPublisher {

    private final RocketMQTemplate rocketMQTemplate;

    public void publish(String topic, String tag, Object payload) {
        String dest = topic + (tag != null ? ":" + tag : "");
        rocketMQTemplate.syncSend(dest, MessageBuilder.withPayload(payload).build());
        log.info("[RocketMQ] sent {}:{}", topic, tag);
    }

    public void publishDelay(String topic, String tag, Object payload, int level) {
        String dest = topic + (tag != null ? ":" + tag : "");
        rocketMQTemplate.syncSend(dest, MessageBuilder.withPayload(payload).build(), 3000, level);
        log.info("[RocketMQ-Delay] sent {}:{} level={}", topic, tag, level);
    }
}
