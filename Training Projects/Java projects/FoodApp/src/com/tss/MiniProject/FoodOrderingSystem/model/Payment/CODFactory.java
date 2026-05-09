package com.tss.MiniProject.FoodOrderingSystem.model.Payment;

public class CODFactory implements PaymentFactory {
    @Override
    public PaymentProcessor createPaymentProcessor() {
        return new CODProcessor();
    }
}
