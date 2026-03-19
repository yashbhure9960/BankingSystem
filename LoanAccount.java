package com.bank.model;

// INHERITANCE + INTERFACE: extends Account AND implements Loanable
public class LoanAccount extends Account implements Loanable {

    private static final double LOAN_INTEREST_RATE = 10.5;
    private double loanAmount;
    private int    tenureMonths;
    private String loanStatus;    // APPLIED | APPROVED | REJECTED | CLOSED
    private double emiAmount;

    public LoanAccount(String accountNumber, String accountHolderName,
                       double loanAmount, int tenureMonths) {
        super(accountNumber, accountHolderName, 0);
        this.loanAmount   = loanAmount;
        this.tenureMonths = tenureMonths;
        this.loanStatus   = "APPLIED";
        this.emiAmount    = calculateEMI();
    }

    // POLYMORPHISM: Implementing abstract methods from Account
    @Override
    public double calculateInterest() {
        return (loanAmount * LOAN_INTEREST_RATE * tenureMonths) / (100 * 12);
    }

    @Override
    public String getAccountType()    { return "LOAN ACCOUNT"; }

    @Override
    public double getMinimumBalance() { return 0; }

    // Implementing Loanable interface
    @Override
    public void applyForLoan(double amount, int months) {
        this.loanAmount   = amount;
        this.tenureMonths = months;
        this.emiAmount    = calculateEMI();
        this.loanStatus   = "APPLIED";
        addTransaction("Loan application submitted for Rs." + amount);
    }

    @Override
    public double calculateEMI() {
        double r   = LOAN_INTEREST_RATE / (12 * 100);
        double emi = (loanAmount * r * Math.pow(1 + r, tenureMonths))
                      / (Math.pow(1 + r, tenureMonths) - 1);
        return Math.round(emi * 100.0) / 100.0;
    }

    @Override
    public boolean isEligibleForLoan() {
        return loanAmount > 0 && loanAmount <= 5000000;
    }

    @Override
    public String getLoanStatus() { return loanStatus; }

    public void approveLoan() {
        if (!isEligibleForLoan()) throw new IllegalStateException("Loan not eligible.");
        loanStatus = "APPROVED";
        setBalance(loanAmount);
        addTransaction("Loan APPROVED. Rs." + loanAmount + " disbursed.");
    }

    public void rejectLoan(String reason) {
        loanStatus = "REJECTED";
        addTransaction("Loan REJECTED. Reason: " + reason);
    }

    public void payEMI() {
        if (!"APPROVED".equals(loanStatus))
            throw new IllegalStateException("Loan is not in APPROVED state.");
        if (getBalance() <= 0) {
            loanStatus = "CLOSED";
            addTransaction("Loan fully repaid. CLOSED.");
            return;
        }
        double payment = Math.min(emiAmount, getBalance());
        setBalance(getBalance() - payment);
        addTransaction("EMI paid: Rs." + payment + " | Remaining: Rs." + getBalance());
        if (getBalance() <= 0) {
            loanStatus = "CLOSED";
            addTransaction("Loan fully repaid. CLOSED.");
        }
    }

    public double getLoanAmount()              { return loanAmount; }
    public int    getTenureMonths()            { return tenureMonths; }
    public double getEmiAmount()               { return emiAmount; }
    public static double getLoanInterestRate() { return LOAN_INTEREST_RATE; }

    @Override
    public String toString() {
        return super.toString() + String.format(
            "\nLoan Amount : Rs.%.2f\nTenure      : %d months\nEMI         : Rs.%.2f\nLoan Status : %s",
            loanAmount, tenureMonths, emiAmount, loanStatus
        );
    }
}