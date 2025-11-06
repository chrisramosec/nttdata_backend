package com.nttdata.customers_microservice.event;

import java.util.UUID;

public record CustomerCreatedEvent(UUID customerId, String fullname, String identification) {}
