package com.bank.account.service;

import com.bank.account.model.Account;
import com.bank.account.repository.AccountRepository;
import com.bank.account.util.AccountNumberGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository repo;

    public Account create(String holderName) {
        String accNo;
        do {
            accNo = AccountNumberGenerator.generate(holderName);
        } while (repo.existsByAccountNumber(accNo));

        Account account = new Account(null, accNo, holderName, 0.0, true);
        return repo.save(account);
    }

    public Account findByAccountNumber(String accountNumber) {
        return repo.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));
    }

    // called by Transaction Service
    public Account updateBalance(String accountNumber, double amount, String operation) {
        Account acc = findByAccountNumber(accountNumber);
        if (!acc.active()) throw new RuntimeException("Account is inactive");

        double newBalance = switch (operation) {
            case "DEPOSIT" -> acc.balance() + amount;
            case "WITHDRAW" -> acc.balance() - amount;
            default -> throw new IllegalArgumentException("Invalid operation");
        };
        if (newBalance < 0) throw new RuntimeException("Insufficient funds");

        Account updated = new Account(acc.id(), acc.accountNumber(), acc.holderName(), newBalance, acc.active());
        return repo.save(updated);
    }
}