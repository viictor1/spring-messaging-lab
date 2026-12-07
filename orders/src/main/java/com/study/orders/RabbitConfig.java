package com.study.orders;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class RabbitConfig {

    @Bean 
    public DirectExchange ordersExchange() {
        return new DirectExchange("orders.exchange");
    }

    @Bean 
    public Queue notificationsQueue() {
        return  QueueBuilder.durable("notifications.order-created")
                    .deadLetterExchange("dead-letter-exchange")
                    .build();
    }

    @Bean 
    public Queue marketingQueue() {
        return new Queue("marketing.order-created");
    }

    @Bean 
    public Binding bindingNotifications(Queue notificationsQueue, DirectExchange ordersExchange) {
        return BindingBuilder.bind(notificationsQueue).to(ordersExchange).with("order.created");
    }

    @Bean 
    public Binding bindingMarketing(Queue marketingQueue, DirectExchange ordersExchange) {
        return BindingBuilder.bind(marketingQueue).to(ordersExchange).with("order.created");
    }

    @Bean 
    public MessageConverter jsonConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
