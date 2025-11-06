package com.nttdata.customers_microservice.api;

import com.nttdata.customers_microservice.domain.CustomerSession;
import com.nttdata.customers_microservice.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerSessionController {
    private final CustomerService customerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerSession create(@RequestBody CustomerSession c) {
        return customerService.create(c);
    }

    @GetMapping
    public List<CustomerSession> list() {
        return customerService.list();
    }

    @GetMapping("/{id}")
    public CustomerSession get(@PathVariable UUID id) {
        return customerService.get(id);
    }

    @PutMapping("/{id}")
    public CustomerSession update(@PathVariable UUID id, @RequestBody CustomerSession c) {
        return customerService.update(id, c);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        customerService.delete(id);
    }
}