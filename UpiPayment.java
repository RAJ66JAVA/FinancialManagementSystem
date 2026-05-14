package com.eazybytes.financialmanagementsystem;

public class UpiPayment implements PaymentService {
    public void processPayment(Double amount) {
        System.out.println("Upi payment is suceesfull " + amount);
    }
}
