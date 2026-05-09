package com.tss.bankingapp.service;

import org.springframework.stereotype.Service;

@Service
public class CardPaymentService implements PaymentService{
    @Override
    public String getPaymentMethod() {
        return "CARD";
    }

    @Override
    public void processPayment(Double amount) {
        System.out.println("Processing Card payment: " + amount);
    }
}
