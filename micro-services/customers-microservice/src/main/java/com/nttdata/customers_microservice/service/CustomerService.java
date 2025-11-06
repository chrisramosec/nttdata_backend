package com.nttdata.customers_microservice.service;

import com.nttdata.customers_microservice.domain.Customer;
import com.nttdata.customers_microservice.domain.CustomerSession;
import com.nttdata.customers_microservice.event.CustomerCreatedEvent;
import com.nttdata.customers_microservice.repository.CustomerSessionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService {
    private final CustomerSessionRepository customerSessionRepository;
    private final RabbitTemplate rabbit;
    private final TopicExchange exchange;

    @Value("${app.events.routingKey:customers.created}")
    private String routingKey;

    public CustomerSession create(CustomerSession cs) {
        CustomerSession saved = customerSessionRepository.save(cs);

        try {
            var eventPayload = new CustomerCreatedEvent(
                    saved.getCustomer().getId(),
                    saved.getCustomer().getFullname(),
                    saved.getCustomer().getIdentification()
            );
            rabbit.convertAndSend(exchange.getName(), routingKey, eventPayload);
            log.info("Evento publicado a {} rk {}: {}", exchange.getName(), routingKey, eventPayload);
        } catch (Exception ex) {
            log.warn("No se pudo publicar evento de cliente creado", ex);
        }

        return saved;
    }

    public List<CustomerSession> list() {
        return customerSessionRepository.findAll();
    }

    public CustomerSession get(UUID id) {
        return customerSessionRepository.findById(id).orElseThrow();
    }

    public CustomerSession update(UUID id, CustomerSession c) {
        CustomerSession cur = get(id);

        Customer p = cur.getCustomer();
        p.setFullname(c.getCustomer().getFullname());
        p.setGender(c.getCustomer().getGender());
        p.setAge(c.getCustomer().getAge());
        p.setAddress(c.getCustomer().getAddress());
        p.setTelephone(c.getCustomer().getTelephone());
        cur.setPassword(c.getPassword());
        cur.setStatus(c.getStatus());
        return customerSessionRepository.save(cur);
    }

    public void delete(UUID id) {
        customerSessionRepository.deleteById(id);
    }
}
