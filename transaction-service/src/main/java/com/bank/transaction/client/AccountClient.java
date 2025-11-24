package com.bank.transaction.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "account-service")
public interface AccountClient {

    @PutMapping("/api/accounts/{accountNumber}/balance")
    void updateBalance(
            @PathVariable String accountNumber,
            @RequestBody UpdateBalanceRequest request
    );
}