package com.nttdata.accounts_microservice.listener;

import com.nttdata.accounts_microservice.event.CustomerCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerCreatedListener {
    private static final Logger log = LoggerFactory.getLogger(CustomerCreatedListener.class);

    @RabbitListener(queues = "${app.events.queue}")
    public void onCustomerCreated(CustomerCreatedEvent ev) {
        log.info("Cliente creado recibido en accounts-microservice: id={}, fullname={}, identification={}",
                ev.getCustomerId(), ev.getFullname(), ev.getIdentification());
    }
}
