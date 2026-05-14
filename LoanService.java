package com.eazybytes.financialmanagementsystem;

public class LoanService {
    public double calculateEMI(double principal, double annualRate, int months) {
        double monthlyRate = annualRate / (double)1200.0F;
        return principal * monthlyRate * Math.pow((double)1.0F + monthlyRate, (double)months) / (Math.pow((double)1.0F + monthlyRate, (double)months) - (double)1.0F);
    }
}
