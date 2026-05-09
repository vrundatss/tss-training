package com.tss.MiniProject.FoodOrderingSystem.model.Payment;

import java.time.LocalDateTime;
import java.util.UUID;

public class Payment {

    private String paymentId;
    private Integer orderId;
    private PaymentMethod method;
    private PaymentStatus status;
    private LocalDateTime paidAt;
    private Double amount;
    private String transaction_reference;

    public Payment() {
    }

    public Payment(Integer orderId, PaymentMethod method , Double amount) {
//        this.paymentId = "P-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        this.orderId = orderId;
        this.method = method;
        this.amount= amount;
        this.status = PaymentStatus.PENDING;
        this.paidAt = LocalDateTime.now();
        this.transaction_reference =  UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }

    public String getPaymentId() {
        return paymentId;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public PaymentMethod getMethod() {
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

    public void markFailed() {
        this.status = PaymentStatus.FAILED;
        this.paidAt = LocalDateTime.now();
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public void setMethod(PaymentMethod method) {
        this.method = method;
    }

    public String getTransaction_reference() {
        return transaction_reference;
    }

    public void setTransaction_reference(String transaction_reference) {
        this.transaction_reference = transaction_reference;
    }

    @Override
    public String toString() {
        return
                "paymentId='" + paymentId + '\'' +
                ", orderId='" + orderId + '\'' +
                ", method=" + method +
                ", status=" + status +
                ", paidAt=" + paidAt +
                ", amount=" + amount +
                ", transaction_reference='" + transaction_reference ;
    }
}