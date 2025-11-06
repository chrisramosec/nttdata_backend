package com.nttdata.customers_microservice;

import com.nttdata.customers_microservice.domain.Customer;
import com.nttdata.customers_microservice.domain.CustomerSession;
import com.nttdata.customers_microservice.repository.CustomerSessionRepository;
import com.nttdata.customers_microservice.service.CustomerService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

class EventPersistTests {

    @Test
    void createPublishesEventAndPersists() {
        CustomerSessionRepository repo = Mockito.mock(CustomerSessionRepository.class);
        RabbitTemplate rabbit = Mockito.mock(RabbitTemplate.class);
        TopicExchange exchange = new TopicExchange("x");

        CustomerService svc = new CustomerService(repo, rabbit, exchange);

        ReflectionTestUtils.setField(svc, "routingKey", "k");

        Customer persona = Customer.builder()
                .fullname("Jose")
                .gender("M")
                .age(30)
                .identification("0101")
                .address("Quito")
                .telephone("2341596")
                .build();

        CustomerSession cs = CustomerSession.builder()
                .customer(persona)
                .password("1234")
                .status(true)
                .build();

        Mockito.when(repo.save(Mockito.any())).thenAnswer(inv -> inv.getArgument(0));

        CustomerSession res = svc.create(cs);

        assertThat(res.getCustomer().getFullname()).isEqualTo("Jose");

        Mockito.verify(rabbit).convertAndSend(
                eq("x"),
                eq("k"),
                any(Object.class)
        );

        Mockito.verifyNoMoreInteractions(rabbit);
    }
}