package com.nttdata.accounts_microservice.service;

import com.nttdata.accounts_microservice.domain.Account;
import com.nttdata.accounts_microservice.domain.Transaction;
import com.nttdata.accounts_microservice.exception.AvailableBalanceException;
import com.nttdata.accounts_microservice.repository.AccountRepository;
import com.nttdata.accounts_microservice.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @Transactional
    public Transaction register(String accountNumber, String operation, BigDecimal amount) {
        Account account = accountRepository.findById(accountNumber).orElseThrow();
        BigDecimal currentBalance = account.getInitialBalance();
        BigDecimal newestBalance = currentBalance.add(amount);

        if (newestBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new AvailableBalanceException();
        }

        account.setInitialBalance(newestBalance);
        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .accountNumber(accountNumber)
                .operation(operation)
                .amount(amount)
                .balance(newestBalance)
                .build();

        return transactionRepository.save(transaction);
    }
}