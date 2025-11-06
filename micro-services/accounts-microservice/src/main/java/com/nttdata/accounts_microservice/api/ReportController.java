package com.nttdata.accounts_microservice.api;

import com.nttdata.accounts_microservice.repository.AccountRepository;
import com.nttdata.accounts_microservice.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reports")
@RequiredArgsConstructor
public class ReportController {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @GetMapping
    public List<Map<String,Object>> statement(
            @RequestParam String customerId,
            @RequestParam String from,
            @RequestParam String to) {
        var fromParsed = OffsetDateTime.parse(from);
        var toParsed = OffsetDateTime.parse(to);

        var customerAccounts = accountRepository.findAll().stream()
                .filter(acc -> acc.getCustomerId().toString().equals(customerId))
                .toList();

        List<Map<String,Object>> data = new ArrayList<>();
        for (var acc: customerAccounts) {
            var transactions = transactionRepository.findByAccountNumberAndDateBetween(acc.getNumber(), fromParsed, toParsed);
            for (var trx: transactions) {
                data.add(Map.of(
                        "Fecha", trx.getDate().toLocalDate().toString(),
                        "Cliente", customerId,
                        "Numero Cuenta", acc.getNumber(),
                        "Tipo", acc.getType(),
                        "Estado", acc.getStatus(),
                        "Movimiento", trx.getAmount(),
                        "Saldo Disponible", trx.getBalance()
                ));
            }
        }
        return data;
    }
}
