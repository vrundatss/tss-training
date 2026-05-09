package com.tss.bankingapp.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class PaymentFactory {

    private final Map<String, PaymentService> paymentServiceMap = new HashMap<>();

    public PaymentFactory(List<PaymentService> paymentServices) {
        for (PaymentService service : paymentServices) {
            paymentServiceMap.put(service.getPaymentMethod(), service);
        }
    }

    public PaymentService getPaymentService(String method) {

        if (method == null) {
            throw new IllegalArgumentException("Payment method cannot be null");
        }

        PaymentService service =
                paymentServiceMap.get(method.trim().toUpperCase());

        if (service == null) {
            throw new IllegalArgumentException("Invalid payment method: " + method);
        }

        return service;
    }
}