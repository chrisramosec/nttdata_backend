package com.nttdata.accounts_microservice.repository;

import com.nttdata.accounts_microservice.domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
    List<Transaction> findByAccountNumberAndDateBetween(String accountNumber, OffsetDateTime from, OffsetDateTime to);
}
