package com.eazybytes.financialmanagementsystem;

public class Customer {
    private int customerId;
    private String customerName;
    private String mobileNo;

    public Customer(int customerId, String customerName, String mobileNo) {
        this.customerName = customerName;
        this.mobileNo = mobileNo;
        this.customerId = customerId;
    }

    public int getCustomerId() {
        return this.customerId;
    }

    public String getCustomerName() {
        return this.customerName;
    }

    public String getMobileNo() {
        return this.mobileNo;
    }
}
