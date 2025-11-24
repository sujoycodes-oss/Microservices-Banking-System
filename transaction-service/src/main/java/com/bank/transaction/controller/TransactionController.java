package com.bank.transaction.controller;

import com.bank.transaction.model.Transaction;
import com.bank.transaction.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService service;

    @PostMapping("/deposit")
    public Transaction deposit(@RequestBody DepositRequest req) {
        return service.deposit(req.accountNumber(), req.amount());
    }

    @PostMapping("/withdraw")
    public Transaction withdraw(@RequestBody WithdrawRequest req) {
        return service.withdraw(req.accountNumber(), req.amount());
    }

    @PostMapping("/transfer")
    public Transaction transfer(@RequestBody TransferRequest req) {
        return service.transfer(req.fromAccount(), req.toAccount(), req.amount());
    }

    @GetMapping("/account/{accountNumber}")
    public List<Transaction> getByAccount(@PathVariable String accountNumber) {
        return service.getByAccount(accountNumber);
    }
}