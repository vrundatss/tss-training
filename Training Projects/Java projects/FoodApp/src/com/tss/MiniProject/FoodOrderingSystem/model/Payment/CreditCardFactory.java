package com.tss.MiniProject.FoodOrderingSystem.model.Payment;

public class CreditCardFactory implements PaymentFactory {
    @Override
    public PaymentProcessor createPaymentProcessor() {
        return new CreditCardProcessor();
    }
}