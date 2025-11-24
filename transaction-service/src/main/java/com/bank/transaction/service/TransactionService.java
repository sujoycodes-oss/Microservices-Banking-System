package com.bank.transaction.service;

import com.bank.transaction.client.AccountClient;
import com.bank.transaction.client.NotificationClient;
import com.bank.transaction.client.NotificationRequest;
import com.bank.transaction.client.UpdateBalanceRequest;
import com.bank.transaction.model.Transaction;
import com.bank.transaction.repository.TransactionRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository repo;
    private final AccountClient accountClient;
    private final NotificationClient notificationClient;

    private static final DateTimeFormatter TXN_ID = DateTimeFormatter.ofPattern("yyyyMMdd");
    private long counter = 1;

    private String nextTxnId() {
        return "TXN-" + LocalDateTime.now().format(TXN_ID) + "-" + String.format("%03d", counter++);
    }

    @CircuitBreaker(name = "accountService", fallbackMethod = "fallbackUpdateBalance")
    public Transaction deposit(String accountNumber, double amount) {
        accountClient.updateBalance(accountNumber, new UpdateBalanceRequest(amount, "DEPOSIT"));

        Transaction tx = new Transaction(
                null,
                nextTxnId(),
                "DEPOSIT",
                amount,
                null,
                accountNumber,
                LocalDateTime.now(),
                "SUCCESS"
        );
        repo.save(tx);
        notificationClient.send(new NotificationRequest("Deposited ₹" + amount + " to " + accountNumber));
        return tx;
    }

    @CircuitBreaker(name = "accountService", fallbackMethod = "fallbackUpdateBalance")
    public Transaction withdraw(String accountNumber, double amount) {
        accountClient.updateBalance(accountNumber, new UpdateBalanceRequest(amount, "WITHDRAW"));

        Transaction tx = new Transaction(
                null, nextTxnId(), "WITHDRAW", amount, accountNumber, null,
                LocalDateTime.now(), "SUCCESS"
        );
        repo.save(tx);
        notificationClient.send(new NotificationRequest("Withdrew ₹" + amount + " from " + accountNumber));
        return tx;
    }

    @CircuitBreaker(name = "accountService", fallbackMethod = "fallbackUpdateBalance")
    public Transaction transfer(String from, String to, double amount) {
        accountClient.updateBalance(from, new UpdateBalanceRequest(amount, "WITHDRAW"));
        accountClient.updateBalance(to, new UpdateBalanceRequest(amount, "DEPOSIT"));

        Transaction tx = new Transaction(
                null, nextTxnId(), "TRANSFER", amount, from, to,
                LocalDateTime.now(), "SUCCESS"
        );
        repo.save(tx);
        notificationClient.send(new NotificationRequest("Transferred ₹" + amount + " from " + from + " to " + to));
        return tx;
    }

    // Fallback when Account Service is down
    public Transaction fallbackUpdateBalance(Exception ex) {
        throw new RuntimeException("Account Service is down. Try again later.");
    }

    public List<Transaction> getByAccount(String accountNumber) {
        return repo.findBySourceAccountOrDestinationAccount(accountNumber, accountNumber);
    }
}