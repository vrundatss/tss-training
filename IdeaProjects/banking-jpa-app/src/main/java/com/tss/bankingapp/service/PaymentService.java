package com.tss.bankingapp.service;

public interface PaymentService {

    String getPaymentMethod();

    void processPayment(Double amount);
}
