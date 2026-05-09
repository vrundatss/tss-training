package com.tss.MiniProject.FoodOrderingSystem.model.Payment;

public class UPIFactory implements PaymentFactory {
    @Override
    public PaymentProcessor createPaymentProcessor() {
        return new UPIProcessor();
    }
}
