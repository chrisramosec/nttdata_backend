package com.nttdata.accounts_microservice.event;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CustomerCreatedEvent {
    private UUID customerId;
    private String fullname;
    private String identification;
}