package com.tss.MiniProject.FoodOrderingSystem.model.Payment;

import java.time.LocalDateTime;
import java.util.UUID;

public class Payment {

    private String paymentId;
    private String orderId;
    private String method;
    private PaymentStatus status;
    private LocalDateTime paidAt;
    private Double amount;

    public Payment(String orderId, String method , Double amount) {
        this.paymentId = "P-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        this.orderId = orderId;
        this.method = method;
        this.status = PaymentStatus.PENDING;
        this.paidAt = LocalDateTime.now();
        this.amount = amount;
    }

    public Payment(String orderId, String method, Double amount, PaymentStatus status, LocalDateTime paidAt) {
        this.paymentId = "P-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        this.orderId = orderId;
        this.method = method;
        this.status = status;
        this.paidAt = paidAt;
        this.amount = amount;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getMethod() {
        return method;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public Double getAmount() {
        return amount;
    }

    public LocalDateTime getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(LocalDateTime paidAt) {
        this.paidAt = paidAt;
    }

    public void nextState() {
        status = status.next(this);
    }

    public void failPayment() {
        status = status.fail(this);
    }

    @Override
    public String toString() {
        return String.format(
                "| %-10s | %-10s | %-10s | %-10s | %-20s |",
                paymentId,
                orderId,
                method,
                status,
                paidAt == null ? "-" : paidAt.toString()
        );
    }

    public void markFailed() {
        this.status = PaymentStatus.FAILED;
        this.paidAt = LocalDateTime.now();
    }
}