package com.bank.transaction.controller;

public record TransferRequest(String fromAccount, String toAccount, double amount) {}