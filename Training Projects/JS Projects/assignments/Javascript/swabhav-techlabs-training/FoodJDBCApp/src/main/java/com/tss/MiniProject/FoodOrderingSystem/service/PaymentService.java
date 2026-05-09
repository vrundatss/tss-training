package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.model.Payment.*;
import com.tss.MiniProject.FoodOrderingSystem.model.order.Order;
import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderStatus;
import com.tss.MiniProject.FoodOrderingSystem.repository.OrderRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.PaymentRepository;
import java.util.Scanner;

public class PaymentService {

    private PaymentRepository paymentRepo;
    private OrderRepository orderRepository;

    public PaymentService(PaymentRepository paymentRepo , OrderRepository orderRepository) {
        this.paymentRepo = paymentRepo;
        this.orderRepository = orderRepository;
    }

    public Payment processPayment(Integer orderId, PaymentMethod method, double amount) {

        Payment payment = new Payment(orderId, method ,amount);

        PaymentProcessor processor =
                PaymentProcessorRegistry.getProcessor(method);

        boolean success = false;

        try {
            success = processor.processPayment(payment, amount);

            if (success) {

                payment.setStatus(PaymentStatus.SUCCESS);

                paymentRepo.save(payment);

                // Update order status
                orderRepository.updateStatus(orderId, OrderStatus.PLACED);

                System.out.println("Payment successful for Order " + orderId);

            } else {

                payment.markFailed();

                paymentRepo.save(payment);

                System.out.println("Payment failed.");
            }

        } catch (Exception e) {

            payment.markFailed();
            paymentRepo.save(payment);

            System.out.println("Payment error: " + e.getMessage());
        }

        return payment;
    }

    public Payment findPaymentByOrderId(Integer orderId) {
        return paymentRepo.findPaymentByOrderId(orderId);
    }

    public boolean handlePayment(Scanner sc, Order order) {

        System.out.println("\nSelect Payment Method:");
        System.out.println("1. UPI");
        System.out.println("2. CARD");
        System.out.println("3. CASH");
        System.out.println("0. Cancel");

        int choice = sc.nextInt();
        sc.nextLine();

        PaymentMethod method;

        switch (choice) {
            case 1 -> method = PaymentMethod.UPI;
            case 2 -> method = PaymentMethod.CREDIT_CARD;
            case 3 -> method = PaymentMethod.COD;
            default -> {
                System.out.println("Payment cancelled.");
                return false;
            }
        }

        Payment payment = processPayment(
                order.getOrderId(),
                method,
                order.getFinalAmount()
        );
        order.setPaymentMethod(method);
        return payment.getStatus() == PaymentStatus.SUCCESS;
    }
}