package com.bank.exception;

public class InsufficientFundsException extends RuntimeException {

    private double requiredAmount;
    private double availableAmount;

    public InsufficientFundsException(double required, double available) {
        super(String.format("Insufficient funds! Required: Rs.%.2f, Available: Rs.%.2f",
              required, available));
        this.requiredAmount  = required;
        this.availableAmount = available;
    }

    public double getRequiredAmount()  { return requiredAmount; }
    public double getAvailableAmount() { return availableAmount; }
}
