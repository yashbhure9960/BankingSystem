package com.bank.model;

// INHERITANCE: CurrentAccount extends Account
public class CurrentAccount extends Account {

    @SuppressWarnings("unused")
    private static final double INTEREST_RATE   = 0.0;
    private static final double MINIMUM_BALANCE = 5000.0;
    private static final double OVERDRAFT_LIMIT = 10000.0;
    private boolean overdraftEnabled;

    public CurrentAccount(String accountNumber, String accountHolderName, double initialDeposit) {
        super(accountNumber, accountHolderName, initialDeposit);
        this.overdraftEnabled = false;
    }

    // POLYMORPHISM: Overriding all 3 abstract methods
    @Override
    public double calculateInterest() { return 0.0; }

    @Override
    public String getAccountType()    { return "CURRENT ACCOUNT"; }

    @Override
    public double getMinimumBalance() {
        return overdraftEnabled ? -OVERDRAFT_LIMIT : MINIMUM_BALANCE;
    }

    // OVERRIDING withdraw to support overdraft
    @Override
    public void withdraw(double amount) {
        if (!isActive()) throw new IllegalStateException("Account is inactive.");
        if (amount <= 0)  throw new IllegalArgumentException("Amount must be positive.");

        double effectiveLimit = overdraftEnabled
            ? getBalance() + OVERDRAFT_LIMIT
            : getBalance() - MINIMUM_BALANCE;

        if (amount > effectiveLimit) {
            throw new IllegalArgumentException(
                "Amount exceeds " + (overdraftEnabled ? "overdraft limit" : "available balance") + "."
            );
        }
        setBalance(getBalance() - amount);
        addTransaction("Withdrawn: Rs." + amount + " | Balance: Rs." + getBalance());
    }

    public void enableOverdraft() {
        this.overdraftEnabled = true;
        addTransaction("Overdraft enabled. Limit: Rs." + OVERDRAFT_LIMIT);
    }

    public void disableOverdraft() {
        if (getBalance() < 0)
            throw new IllegalStateException("Cannot disable overdraft while balance is negative.");
        this.overdraftEnabled = false;
        addTransaction("Overdraft disabled.");
    }

    public boolean isOverdraftEnabled()      { return overdraftEnabled; }
    public static double getOverdraftLimit() { return OVERDRAFT_LIMIT; }
}