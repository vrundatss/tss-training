package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.data.DataStore;
import com.tss.MiniProject.FoodOrderingSystem.model.Payment.Payment;

import java.util.concurrent.ConcurrentMap;

public class PaymentRepository extends GenericBaseRepository<Payment> {

    private final DataStore dataStore = DataStore.getInstance();

    @Override
    protected ConcurrentMap<String, Payment> getStore() {
        return dataStore.getPayments();
    }

    @Override
    protected String getId(Payment payment) {
        return payment.getPaymentId();
    }
}