package com.eazybytes.financialmanagementsystem;

import java.sql.SQLException;

abstract class Account {
    protected String accountNo;
    protected Customer customer;
    protected double balance;

    public Account(String accountNo, Customer customer, double balance) {
        this.accountNo = accountNo;
        this.customer = customer;
        this.balance = balance;
    }

    public abstract double calculateInterest();

    public synchronized void deposit(double amount) throws SQLException {
        if (amount < (double)0.0F) {
            throw new IllegalArgumentException("Invalid Deposit amount");
        } else {
            this.balance += amount;
        }
    }

    public synchronized void withdraw(double amount) throws Exception {
        if (amount > this.balance) {
            throw new InsufficientBalanceException("Insufficient balance");
        } else {
            this.balance -= amount;
        }
    }

    public void showBalance() {
        System.out.println("Current Balance: " + this.balance);
    }

    public String getAccountNo() {
        return this.accountNo;
    }
}
