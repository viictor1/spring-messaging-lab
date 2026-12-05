package com.study.notifications;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderListener {

    @RabbitListener(queues = "notifications.order-created")
    public void receive(OrderCreated order) {
        System.out.println("Received order created: " + order);
    }
}