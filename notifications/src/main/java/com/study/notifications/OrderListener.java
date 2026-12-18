package com.study.notifications;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.data.redis.core.StringRedisTemplate;
import java.time.Duration;

@Component
public class OrderListener {

    private static final Logger log = LoggerFactory.getLogger(OrderListener.class);

    private final StringRedisTemplate redis;

    public OrderListener(StringRedisTemplate redis) {
        this.redis = redis;
    }

    @RabbitListener(queues = "notifications.order-created")
    public void onOrderCreated(OrderCreated order) {

        String key = "processed:" + order.id();

        Boolean firstTime = redis.opsForValue()
                .setIfAbsent(key, "1", Duration.ofHours(24));

        if (!firstTime) {
            log.info("Duplicate, ignoring: {}", order.id());
            return;
        }

        log.info("Received order created: {}", order);
    }
}