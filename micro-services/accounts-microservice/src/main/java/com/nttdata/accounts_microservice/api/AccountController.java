package com.nttdata.accounts_microservice.api;

import com.nttdata.accounts_microservice.domain.Account;
import com.nttdata.accounts_microservice.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountRepository accountRepository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Account create(@RequestBody Account account) {
        return accountRepository.save(account);
    }

    @GetMapping public List<Account> list() {
        return accountRepository.findAll();
    }

    @GetMapping("/{accountnumber}") public Account get(@PathVariable String accountNumber) {
        return accountRepository.findById(accountNumber).orElseThrow();
    }

    @PutMapping("/{accountnumber}") public Account update(@PathVariable String accountNumber, @RequestBody Account account){
        Account currentAccount = accountRepository.findById(accountNumber).orElseThrow();
        currentAccount.setType(account.getType());
        currentAccount.setStatus(account.getStatus());
        return accountRepository.save(currentAccount);
    }
    @DeleteMapping("/{accountnumber}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String accountNumber) {
        accountRepository.deleteById(accountNumber);
    }
}
