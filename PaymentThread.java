package com.eazybytes.financialmanagementsystem;

public class PaymentThread extends Thread {
    private PaymentService paymentService;
    private double amount;

    public PaymentThread(PaymentService paymentService, double amount) {
        this.paymentService = paymentService;
        this.amount = amount;
    }

    public void run() {
        this.paymentService.processPayment(this.amount);
        System.out.println(Thread.currentThread().getName() + " Payment Completed");
    }
}
