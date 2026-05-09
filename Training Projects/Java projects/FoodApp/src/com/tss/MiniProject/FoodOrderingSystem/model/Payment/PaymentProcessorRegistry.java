package com.tss.MiniProject.FoodOrderingSystem.model.Payment;

import java.util.HashMap;
import java.util.Map;

public class PaymentProcessorRegistry {

    private static final Map<PaymentMethod, PaymentProcessor> processors = new HashMap<>();

    static {
        processors.put(PaymentMethod.COD, new CODProcessor());
        processors.put(PaymentMethod.UPI, new UPIProcessor());
        processors.put(PaymentMethod.CREDIT_CARD, new CreditCardProcessor());
    }

    public static PaymentProcessor getProcessor(PaymentMethod method) {

        PaymentProcessor processor = processors.get(method);

        if (processor == null) {
            throw new RuntimeException("Unsupported payment method: " + method);
        }

        return processor;
    }
}