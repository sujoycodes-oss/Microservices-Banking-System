package com.bank.transaction.controller;

public record DepositRequest(String accountNumber, double amount) {}