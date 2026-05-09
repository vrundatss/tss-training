package com.tss.MiniProject.FoodOrderingSystem.model.Payment;

import java.time.LocalDateTime;

public class CODProcessor implements PaymentProcessor {

    @Override
    public boolean processPayment(Payment payment, double amount) {

        System.out.println("COD selected — payment will be collected on delivery.");

        payment.nextState();
        payment.setPaidAt(LocalDateTime.now());

//        System.out.println("Credit Card Payment Successful!");

        return true;
    }
}