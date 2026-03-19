package com.bank.model;

// INHERITANCE: SavingsAccount extends Account
public class SavingsAccount extends Account {

    private static final double INTEREST_RATE             = 4.0;
    private static final double MINIMUM_BALANCE           = 1000.0;
    private static final int    MAX_WITHDRAWALS_PER_MONTH = 5;
    private int withdrawalCount;

    public SavingsAccount(String accountNumber, String accountHolderName, double initialDeposit) {
        super(accountNumber, accountHolderName, initialDeposit);
        this.withdrawalCount = 0;
    }

    // POLYMORPHISM: Overriding all 3 abstract methods
    @Override
    public double calculateInterest() {
        return (getBalance() * INTEREST_RATE) / 100;
    }

    @Override
    public String getAccountType()    { return "SAVINGS ACCOUNT"; }

    @Override
    public double getMinimumBalance() { return MINIMUM_BALANCE; }

    // OVERRIDING withdraw to add monthly withdrawal limit
    @Override
    public void withdraw(double amount) {
        if (withdrawalCount >= MAX_WITHDRAWALS_PER_MONTH) {
            throw new IllegalStateException(
                "Monthly withdrawal limit of " + MAX_WITHDRAWALS_PER_MONTH + " reached."
            );
        }
        super.withdraw(amount);
        withdrawalCount++;
    }

    public void applyMonthlyInterest() {
        double interest = calculateInterest() / 12;
        setBalance(getBalance() + interest);
        addTransaction("Monthly interest applied: Rs." + String.format("%.2f", interest));
    }

    public void resetMonthlyWithdrawals()   { withdrawalCount = 0; }
    public int  getRemainingWithdrawals()    { return MAX_WITHDRAWALS_PER_MONTH - withdrawalCount; }
    public static double getInterestRate()   { return INTEREST_RATE; }
}