package com.bank.account.controller;

import com.bank.account.model.Account;
import com.bank.account.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService service;

    @PostMapping
    public Account create(@RequestBody Map<String, String> body) {
        return service.create(body.get("holderName"));
    }

    @GetMapping("/{accountNumber}")
    public Account get(@PathVariable String accountNumber) {
        return service.findByAccountNumber(accountNumber);
    }

    @PutMapping("/{accountNumber}/balance")
    public Account updateBalance(@PathVariable String accountNumber, @RequestBody Map<String, Object> body) {
        double amount = ((Number) body.get("amount")).doubleValue();
        String operation = (String) body.get("operation");
        return service.updateBalance(accountNumber, amount, operation);
    }
}