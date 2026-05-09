package com.tss.bankingapp.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class CashPaymentService implements PaymentService{

    @Override
    public String getPaymentMethod() {
        return "CASH";
    }

    @Override
    public void processPayment(Double amount) {
        System.out.println("Processing Cash payment: " + amount);
    }
}
