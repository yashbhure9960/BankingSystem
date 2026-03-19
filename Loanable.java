package com.bank.model;

// INTERFACE: Contract for any loan-capable account
public interface Loanable {

    void    applyForLoan(double amount, int tenureMonths);
    double  calculateEMI();
    boolean isEligibleForLoan();
    String  getLoanStatus();
}