package com.bank.main;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientFundsException;
import com.bank.exception.InvalidTransactionException;
import com.bank.model.Account;
import com.bank.model.AccountHolder;
import com.bank.model.CurrentAccount;
import com.bank.model.FixedDepositAccount;
import com.bank.model.LoanAccount;
import com.bank.model.SavingsAccount;
import com.bank.operations.BankManager;

public class BankApp {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("     JAVA BANKING SYSTEM - OOP Demo      ");
        System.out.println("==========================================\n");

        BankManager bank = BankManager.getInstance("JavaBank India");

        System.out.println("--- STEP 1: Creating Account Holders ---");
        AccountHolder rohit = bank.createHolder("Rohit Sharma", "rohit@email.com", "9876543210", "Mumbai");
        AccountHolder priya = bank.createHolder("Priya Mehta",  "priya@email.com", "9123456789", "Pune");
        AccountHolder arjun = bank.createHolder("Arjun Singh",  "arjun@email.com", "9988776655", "Delhi");

        System.out.println("\n--- STEP 2: Opening Savings Accounts ---");
        SavingsAccount rohitSavings = bank.openSavingsAccount(rohit.getHolderId(), 10000);
        SavingsAccount priyaSavings = bank.openSavingsAccount(priya.getHolderId(), 5000);

        System.out.println("\n--- STEP 3: Opening Current Account ---");
        CurrentAccount arjunCurrent = bank.openCurrentAccount(arjun.getHolderId(), 25000);

        System.out.println("\n--- STEP 4: Transactions ---");
        bank.deposit(rohitSavings.getAccountNumber(), 5000);
        bank.deposit(priyaSavings.getAccountNumber(), 2000);
        bank.withdraw(rohitSavings.getAccountNumber(), 3000);
        bank.withdraw(arjunCurrent.getAccountNumber(), 10000);

        System.out.println("\n--- STEP 5: Fund Transfer ---");
        bank.transfer(rohitSavings.getAccountNumber(), priyaSavings.getAccountNumber(), 2000);

        System.out.println("\n--- STEP 6: Fixed Deposit ---");
        FixedDepositAccount rohitFD = bank.openFixedDeposit(rohit.getHolderId(), 50000, 12);
        System.out.printf("  FD Interest : Rs.%.2f%n", rohitFD.calculateInterest());
        System.out.printf("  SA Interest : Rs.%.2f%n", rohitSavings.calculateInterest());
        System.out.printf("  CA Interest : Rs.%.2f%n", arjunCurrent.calculateInterest());

        System.out.println("\n--- STEP 7: Loan Account ---");
        LoanAccount priyaLoan = bank.applyForLoan(priya.getHolderId(), 200000, 24);
        System.out.println("  Loan Status : " + priyaLoan.getLoanStatus());
        System.out.println("  EMI Amount  : Rs." + priyaLoan.getEmiAmount());
        priyaLoan.payEMI();

        System.out.println("\n--- STEP 8: Overdraft ---");
        arjunCurrent.enableOverdraft();
        bank.withdraw(arjunCurrent.getAccountNumber(), 5000);
        System.out.println("  Balance after overdraft: Rs." + arjunCurrent.getBalance());

        System.out.println("\n--- STEP 9: Polymorphism Demo ---");
        Account[] allAccounts = {rohitSavings, arjunCurrent, rohitFD, priyaLoan};
        for (Account acc : allAccounts) {
            System.out.printf("  %-25s -> Rs.%.2f%n",
                acc.getAccountType(), acc.calculateInterest());
        }

        System.out.println("\n--- STEP 10: Exception Handling ---");
        try {
            bank.withdraw(priyaSavings.getAccountNumber(), 999999);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            bank.checkBalance("INVALID_ACC");
        } catch (AccountNotFoundException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            bank.openSavingsAccount(rohit.getHolderId(), 100);
        } catch (InvalidTransactionException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n--- STEP 11: Account Statements ---");
        bank.printStatement(rohitSavings.getAccountNumber());
        bank.printStatement(priyaLoan.getAccountNumber());

        bank.printAllHolders();

        System.out.println("\nBanking System Demo Complete!");
    }
}

