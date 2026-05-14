package com.eazybytes.financialmanagementsystem;

public class CurrentAccount extends Account {
    public CurrentAccount(String accountNo, Customer customer, double balance) {
        super(accountNo, customer, balance);
    }

    public double calculateInterest() {
        return (double)0.0F;
    }
}
