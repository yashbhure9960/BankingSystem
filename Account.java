package com.bank.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// ABSTRACTION: Abstract class — cannot be instantiated directly
public abstract class Account {

    // ENCAPSULATION: All fields private
    private String        accountNumber;
    private String        accountHolderName;
    private double        balance;
    private LocalDateTime createdAt;
    private List<String>  transactionHistory;
    private boolean       isActive;

    public Account(String accountNumber, String accountHolderName, double initialDeposit) {
        this.accountNumber      = accountNumber;
        this.accountHolderName  = accountHolderName;
        this.balance            = initialDeposit;
        this.createdAt          = LocalDateTime.now();
        this.transactionHistory = new ArrayList<>();
        this.isActive           = true;
        addTransaction("Account created with initial deposit: Rs." + initialDeposit);
    }

    // ABSTRACTION: Subclasses MUST implement these 3 methods
    public abstract double calculateInterest();
    public abstract String getAccountType();
    public abstract double getMinimumBalance();

    public void deposit(double amount) {
        if (!isActive) throw new IllegalStateException("Account is inactive.");
        if (amount <= 0) throw new IllegalArgumentException("Deposit amount must be positive.");
        this.balance += amount;
        addTransaction("Deposited: Rs." + amount + " | Balance: Rs." + balance);
    }

    public void withdraw(double amount) {
        if (!isActive) throw new IllegalStateException("Account is inactive.");
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal amount must be positive.");
        if ((balance - amount) < getMinimumBalance())
            throw new IllegalArgumentException("Insufficient balance. Minimum: Rs." + getMinimumBalance());
        this.balance -= amount;
        addTransaction("Withdrawn: Rs." + amount + " | Balance: Rs." + balance);
    }

    protected void addTransaction(String message) {
        transactionHistory.add("[" + LocalDateTime.now() + "] " + message);
    }

    // Getters
    public String        getAccountNumber()      { return accountNumber; }
    public String        getAccountHolderName()  { return accountHolderName; }
    public double        getBalance()            { return balance; }
    public LocalDateTime getCreatedAt()          { return createdAt; }
    public boolean       isActive()              { return isActive; }
    public List<String>  getTransactionHistory() { return new ArrayList<>(transactionHistory); }

    // Setters
    public void setAccountHolderName(String name) { this.accountHolderName = name; }
    public void setBalance(double balance)         { this.balance = balance; }
    public void setActive(boolean active)          { this.isActive = active; }

    @Override
    public String toString() {
        return String.format(
            "=== %s ===\nAccount No : %s\nHolder     : %s\nBalance    : Rs.%.2f\nStatus     : %s\nCreated    : %s",
            getAccountType(), accountNumber, accountHolderName, balance,
            isActive ? "Active" : "Inactive", createdAt.toLocalDate()
        );
    }
}