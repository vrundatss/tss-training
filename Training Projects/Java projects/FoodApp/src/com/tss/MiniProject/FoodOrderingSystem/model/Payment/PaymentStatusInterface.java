package com.tss.MiniProject.FoodOrderingSystem.model.Payment;

public interface PaymentStatusInterface {
    void next(Payment payment);
    void fail(Payment payment);
    String getName();
}