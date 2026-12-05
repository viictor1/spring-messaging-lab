package com.study.notifications;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.support.converter.MessageConverter;

@Configuration 
public class RabbitConfig {

    @Bean 
    public MessageConverter jsonConverter() {
        return new Jackson2JsonMessageConverter();
    }

}
