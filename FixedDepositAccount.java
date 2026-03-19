package com.bank.model;

import java.time.LocalDate;

// INHERITANCE: FixedDepositAccount extends Account
public class FixedDepositAccount extends Account {

    private static final double INTEREST_RATE   = 7.5;
    private static final double MINIMUM_BALANCE = 0;
    private LocalDate maturityDate;
    private int       tenureMonths;
    private boolean   matured;

    public FixedDepositAccount(String accountNumber, String accountHolderName,
                                double depositAmount, int tenureMonths) {
        super(accountNumber, accountHolderName, depositAmount);
        this.tenureMonths = tenureMonths;
        this.maturityDate = LocalDate.now().plusMonths(tenureMonths);
        this.matured      = false;
    }

    // POLYMORPHISM: Overriding all 3 abstract methods
    @Override
    public double calculateInterest() {
        return (getBalance() * INTEREST_RATE * tenureMonths) / (100 * 12);
    }

    @Override
    public String getAccountType()    { return "FIXED DEPOSIT ACCOUNT"; }

    @Override
    public double getMinimumBalance() { return MINIMUM_BALANCE; }

    // FD cannot accept more deposits
    @Override
    public void deposit(double amount) {
        throw new UnsupportedOperationException("Cannot add to an existing FD. Open a new FD.");
    }

    // Premature withdrawal = 1% penalty
    @Override
    public void withdraw(double amount) {
        if (!LocalDate.now().isAfter(maturityDate) && !matured) {
            double penalty = getBalance() * 0.01;
            System.out.println("Warning: Premature penalty: Rs." + String.format("%.2f", penalty));
            setBalance(getBalance() - penalty);
            addTransaction("Premature penalty: Rs." + String.format("%.2f", penalty));
        }
        super.withdraw(amount);
        matured = true;
    }

    public void checkMaturity() {
        if (LocalDate.now().isAfter(maturityDate)) {
            double interest = calculateInterest();
            setBalance(getBalance() + interest);
            matured = true;
            addTransaction("FD matured. Interest credited: Rs." + String.format("%.2f", interest));
            System.out.println("FD Matured! Interest: Rs." + String.format("%.2f", interest));
        } else {
            System.out.println("FD matures on: " + maturityDate);
        }
    }

    public LocalDate getMaturityDate()     { return maturityDate; }
    public int       getTenureMonths()     { return tenureMonths; }
    public boolean   isMatured()           { return matured; }
    public double    getMaturityAmount()   { return getBalance() + calculateInterest(); }
    public static double getInterestRate() { return INTEREST_RATE; }

    @Override
    public String toString() {
        return super.toString() + String.format(
            "\nTenure     : %d months\nMatures On : %s\nMaturity   : Rs.%.2f",
            tenureMonths, maturityDate, getMaturityAmount()
        );
    }
}