package com.bank.model;

import java.util.ArrayList;
import java.util.List;

// ENCAPSULATION: All fields private
// FILE RENAMED: BankClient.java -> AccountHolder.java
// CLASS RENAMED: BankClient -> AccountHolder
public class AccountHolder {

    private String        holderId;
    private String        fullName;
    private String        email;
    private String        phone;
    private String        address;
    private List<Account> accounts;

    public AccountHolder(String holderId, String fullName, String email,
                         String phone, String address) {
        this.holderId = holderId;
        this.fullName = fullName;
        this.email    = email;
        this.phone    = phone;
        this.address  = address;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void removeAccount(String accountNumber) {
        accounts.removeIf(a -> a.getAccountNumber().equals(accountNumber));
    }

    public Account getAccount(String accountNumber) {
        return accounts.stream()
            .filter(a -> a.getAccountNumber().equals(accountNumber))
            .findFirst()
            .orElse(null);
    }

    public List<Account> getAllAccounts() { return new ArrayList<>(accounts); }

    // Getters
    public String getHolderId()  { return holderId; }
    public String getFullName()  { return fullName; }
    public String getEmail()     { return email; }
    public String getPhone()     { return phone; }
    public String getAddress()   { return address; }

    // Setters
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setEmail(String email)       { this.email    = email; }
    public void setPhone(String phone)       { this.phone    = phone; }
    public void setAddress(String address)   { this.address  = address; }

    @Override
    public String toString() {
        return String.format(
            "Holder ID   : %s\nFull Name   : %s\nEmail       : %s\nPhone       : %s\nAccounts    : %d",
            holderId, fullName, email, phone, accounts.size()
        );
    }
}