package com.bank.transaction.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "transactions")
public record Transaction(
        @Id String id,
        String transactionId,
        String type,
        double amount,
        String sourceAccount,
        String destinationAccount,
        LocalDateTime timestamp,
        String status
) {}
