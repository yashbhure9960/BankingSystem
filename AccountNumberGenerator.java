package com.bank.util;

import java.util.concurrent.atomic.AtomicInteger;

public class AccountNumberGenerator {

    private static final AtomicInteger counter = new AtomicInteger(1000);

    private AccountNumberGenerator() {}

    public static String generateAccountNumber(String prefix) {
        return prefix + String.format("%06d", counter.getAndIncrement());
    }

    public static String generateSavingsAccountNumber() { return generateAccountNumber("SAV"); }
    public static String generateCurrentAccountNumber() { return generateAccountNumber("CUR"); }
    public static String generateFDAccountNumber()      { return generateAccountNumber("FXD"); }
    public static String generateLoanAccountNumber()    { return generateAccountNumber("LON"); }
    public static String generateHolderId()             { return generateAccountNumber("HLD"); }
}