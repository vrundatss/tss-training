package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.model.Payment.Payment;
import java.util.List;

public interface PaymentRepository {
    void save(Payment payment);

//    Payment findByPaymentId(String paymentId);

//    Payment findByOrderId(String orderId);

    Payment findPaymentByOrderId(Integer orderId);

//    List<Payment> findAll();

//    double getTotalSuccessfulPayments();

    double getTotalSpentByCustomer(String customerId);
}
