package com.nttdata.customers_microservice.repository;

import com.nttdata.customers_microservice.domain.CustomerSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CustomerSessionRepository extends JpaRepository<CustomerSession, UUID> {
    Optional<CustomerSession> findByCustomerIdentification(String identification);
}
