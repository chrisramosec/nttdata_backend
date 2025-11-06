package com.nttdata.accounts_microservice;

import com.nttdata.accounts_microservice.domain.Account;
import com.nttdata.accounts_microservice.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
class OperationTransactionTests {

    @Autowired
    MockMvc mvc;

    @Autowired
    AccountRepository accountRepository;

    @Test
    void makeDeposit() throws Exception {
        accountRepository.save(
                Account.builder()
                        .number("225487")
                        .type("Corriente")
                        .initialBalance(new BigDecimal("100"))
                        .status(true)
                        .customerId(java.util.UUID.randomUUID())
                        .build()
        );

        mvc.perform(post("/transactions")
                        .param("accountNumber", "225487")
                        .param("operation", "DEPOSITO")
                        .param("amount", "600"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value("700.00"));
    }
}