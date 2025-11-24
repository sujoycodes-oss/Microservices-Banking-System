package com.bank.transaction.controller;

public record WithdrawRequest(String accountNumber, double amount) {}