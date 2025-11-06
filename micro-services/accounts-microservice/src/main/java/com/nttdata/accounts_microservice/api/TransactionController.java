package com.nttdata.accounts_microservice.api;

import com.nttdata.accounts_microservice.domain.Transaction;
import com.nttdata.accounts_microservice.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService transactionService;

    @PostMapping
    public Transaction make(
            @RequestParam String accountNumber,
            @RequestParam String operation,
            @RequestParam BigDecimal amount) {
        BigDecimal realAmount = "RETIRO".equalsIgnoreCase(operation) ? amount.negate() : amount;
        return transactionService.register(accountNumber, operation, realAmount);
    }
}
