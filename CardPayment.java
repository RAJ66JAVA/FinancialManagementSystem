package com.eazybytes.financialmanagementsystem;

public class CardPayment implements PaymentService {
    public void processPayment(Double amount) {
        System.out.println("Card payment is suceesfull " + amount);
    }
}
