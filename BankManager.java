package com.bank.operations;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientFundsException;
import com.bank.exception.InvalidTransactionException;
import com.bank.model.Account;
import com.bank.model.AccountHolder;
import com.bank.model.CurrentAccount;
import com.bank.model.FixedDepositAccount;
import com.bank.model.LoanAccount;
import com.bank.model.SavingsAccount;
import com.bank.util.AccountNumberGenerator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BankManager {

    private static BankManager            instance;
    private Map<String, AccountHolder>    holders;
    private Map<String, Account>          accounts;
    private String bankName;

    private BankManager(String bankName) {
        this.bankName = bankName;
        this.holders  = new HashMap<>();
        this.accounts = new HashMap<>();
    }

    public static BankManager getInstance(String bankName) {
        if (instance == null) {
            instance = new BankManager(bankName);
        }
        return instance;
    }

    public AccountHolder createHolder(String fullName, String email,
                                      String phone, String address) {
        String        id     = AccountNumberGenerator.generateHolderId();
        AccountHolder holder = new AccountHolder(id, fullName, email, phone, address);
        holders.put(id, holder);
        System.out.println("Holder created: " + id + " | " + fullName);
        return holder;
    }

    public AccountHolder getHolder(String holderId) {
        AccountHolder h = holders.get(holderId);
        if (h == null) throw new AccountNotFoundException("Holder not found: " + holderId);
        return h;
    }

    public SavingsAccount openSavingsAccount(String holderId, double deposit) {
        AccountHolder  holder = getHolder(holderId);
        validateDeposit(deposit, 1000);
        String         no     = AccountNumberGenerator.generateSavingsAccountNumber();
        SavingsAccount acc    = new SavingsAccount(no, holder.getFullName(), deposit);
        accounts.put(no, acc);
        holder.addAccount(acc);
        System.out.println("Savings Account opened: " + no);
        return acc;
    }

    public CurrentAccount openCurrentAccount(String holderId, double deposit) {
        AccountHolder  holder = getHolder(holderId);
        validateDeposit(deposit, 5000);
        String         no     = AccountNumberGenerator.generateCurrentAccountNumber();
        CurrentAccount acc    = new CurrentAccount(no, holder.getFullName(), deposit);
        accounts.put(no, acc);
        holder.addAccount(acc);
        System.out.println("Current Account opened: " + no);
        return acc;
    }

    public FixedDepositAccount openFixedDeposit(String holderId, double amount, int tenure) {
        AccountHolder       holder = getHolder(holderId);
        validateDeposit(amount, 5000);
        String              no     = AccountNumberGenerator.generateFDAccountNumber();
        FixedDepositAccount acc    = new FixedDepositAccount(no, holder.getFullName(), amount, tenure);
        accounts.put(no, acc);
        holder.addAccount(acc);
        System.out.printf("FD opened: %s | Maturity: Rs.%.2f%n", no, acc.getMaturityAmount());
        return acc;
    }

    public LoanAccount applyForLoan(String holderId, double amount, int tenure) {
        AccountHolder holder = getHolder(holderId);
        String        no     = AccountNumberGenerator.generateLoanAccountNumber();
        LoanAccount   loan   = new LoanAccount(no, holder.getFullName(), amount, tenure);
        loan.approveLoan();
        accounts.put(no, loan);
        holder.addAccount(loan);
        System.out.printf("Loan created: %s | EMI: Rs.%.2f%n", no, loan.getEmiAmount());
        return loan;
    }

    public void deposit(String accountNumber, double amount) {
        Account acc = getAccount(accountNumber);
        try {
            acc.deposit(amount);
            System.out.printf("Deposited Rs.%.2f to %s | Balance: Rs.%.2f%n",
                amount, accountNumber, acc.getBalance());
        } catch (Exception e) {
            throw new InvalidTransactionException(e.getMessage());
        }
    }

    public void withdraw(String accountNumber, double amount) {
        Account acc = getAccount(accountNumber);
        try {
            acc.withdraw(amount);
            System.out.printf("Withdrawn Rs.%.2f from %s | Balance: Rs.%.2f%n",
                amount, accountNumber, acc.getBalance());
        } catch (IllegalArgumentException e) {
            throw new InsufficientFundsException(amount, acc.getBalance());
        }
    }

    public void transfer(String from, String to, double amount) {
        Account fromAcc = getAccount(from);
        Account toAcc   = getAccount(to);
        try {
            fromAcc.withdraw(amount);
            toAcc.deposit(amount);
            System.out.printf("Transferred Rs.%.2f from %s to %s%n", amount, from, to);
        } catch (IllegalArgumentException e) {
            throw new InsufficientFundsException(amount, fromAcc.getBalance());
        }
    }

    public Account getAccount(String no) {
        Account a = accounts.get(no);
        if (a == null) throw new AccountNotFoundException(no);
        return a;
    }

    public double checkBalance(String no) { return getAccount(no).getBalance(); }

    public void printStatement(String accountNumber) {
        Account acc = getAccount(accountNumber);
        System.out.println("\n" + "=".repeat(60));
        System.out.println(acc);
        System.out.println("-".repeat(60) + "\nTRANSACTION HISTORY:");
        acc.getTransactionHistory().forEach(t -> System.out.println("  " + t));
        System.out.println("=".repeat(60));
    }

    public void printAllHolders() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("          " + bankName + " - ALL ACCOUNT HOLDERS");
        System.out.println("=".repeat(60));
        if (holders.isEmpty()) {
            System.out.println("No holders registered.");
        } else {
            holders.values().forEach(h -> {
                System.out.println(h);
                System.out.println("-".repeat(60));
            });
        }
    }

    public List<Account> getAllAccounts() { return new ArrayList<>(accounts.values()); }

    private void validateDeposit(double amount, double min) {
        if (amount < min)
            throw new InvalidTransactionException("Min deposit Rs." + min + ". Got Rs." + amount);
    }

    public String getBankName() { return bankName; }
}
