package com.bank.account.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "accounts")
public record Account(
        @Id String id,
        String accountNumber,
        String holderName,
        double balance,
        boolean active
) {}