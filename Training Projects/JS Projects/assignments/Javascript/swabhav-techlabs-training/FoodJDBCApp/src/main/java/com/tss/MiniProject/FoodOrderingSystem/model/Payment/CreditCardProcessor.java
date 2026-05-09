package com.tss.MiniProject.FoodOrderingSystem.model.Payment;

import java.time.LocalDateTime;

public class CreditCardProcessor implements PaymentProcessor {

    @Override
    public boolean processPayment(Payment payment, double amount) {

        System.out.println("Processing Credit Card Payment of ₹" + amount);

        payment.nextState();
        payment.setPaidAt(LocalDateTime.now());

        System.out.println("Credit Card Payment Successful!");

        return true;
    }
}