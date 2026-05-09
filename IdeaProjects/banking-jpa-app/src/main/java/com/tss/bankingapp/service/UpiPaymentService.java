package com.tss.bankingapp.service;

import org.springframework.stereotype.Service;

@Service
public class UpiPaymentService implements PaymentService{
    @Override
    public String getPaymentMethod() {
        return "UPI";
    }

    @Override
    public void processPayment(Double amount) {
        System.out.println("Processing UPI payment: " + amount);
    }
}
