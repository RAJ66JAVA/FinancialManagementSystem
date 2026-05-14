package com.eazybytes.financialmanagementsystem;

public class SavingsAccount extends Account {
    private static final double RATE = (double)7.5F;

    public SavingsAccount(String accountNo, Customer customer, double balance) {
        super(accountNo, customer, balance);
    }

    public double calculateInterest() {
        return this.balance * (double)7.5F / (double)100.0F;
    }
}
