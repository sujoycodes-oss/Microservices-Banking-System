package com.bank.transaction.client;

public record UpdateBalanceRequest(double amount, String operation) {
}
