package com.nttdata.accounts_microservice.repository;

import com.nttdata.accounts_microservice.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, String> {}
