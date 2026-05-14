package com.eazybytes.financialmanagementsystem;

public class FixedDepositAccount extends Account {
    private static final double RATE = (double)8.5F;
    private int years;

    public FixedDepositAccount(String accountNo, Customer customer, double balance, int years) {
        super(accountNo, customer, balance);
        this.years = years;
    }

    public double calculateInterest() {
        return this.balance * Math.pow(1.085, (double)this.years) - this.balance;
    }
}
