package com.nttdata.customers_microservice.config;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EventConfig {
    @Bean
    public TopicExchange customersExchange(@Value("${app.events.exchange}") String ex) {
        return new TopicExchange(ex, true, false);
    }

    @Bean
    public Queue customersQueue(@Value("${app.events.queue}") String q) {
        return new Queue(q, true);
    }

    @Bean
    public Binding binding(Queue q, TopicExchange ex, @Value("${app.events.routingKey}") String rk) {
        return BindingBuilder.bind(q).to(ex).with(rk);
    }
}