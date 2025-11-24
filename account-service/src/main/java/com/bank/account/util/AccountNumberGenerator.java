package com.bank.account.util;

import java.util.Random;

public class AccountNumberGenerator {
    private static final Random rnd = new Random();

    public static String generate(String holderName) {
        String name = holderName == null ? "" : holderName;
        String clean = name.replaceAll("[^A-Za-z]", "").toUpperCase();
        return (clean + "XXX").substring(0, 3) + (1000 + rnd.nextInt(9000));
    }
}