package com.tss.MiniProject.FoodOrderingSystem.model.Order;

import java.time.LocalDateTime;
import java.util.Map;

public class Order {

    private String orderId;
    private String customerId;
    private Map<String, Integer> itemIdQty;

    private double totalAmount;
    private double discount;
    private double finalAmount;

    private String deliveryAgentId;
    private OrderStatus status;

    private LocalDateTime createdAt;

    private String appliedDiscountStrategy;
    private String address;
    private String paymentMethod;


    // No-arg constructor
    public Order() {}

    // Private constructor used by Builder
    private Order(Builder builder) {
        this.orderId = builder.orderId;
        this.customerId = builder.customerId;
        this.itemIdQty = builder.itemIdQty;
        this.totalAmount = builder.totalAmount;
        this.discount = builder.discount;
        this.finalAmount = builder.finalAmount;
        this.deliveryAgentId = builder.deliveryAgentId;
        this.status = builder.status;
        this.createdAt = builder.createdAt;
        this.appliedDiscountStrategy = builder.appliedDiscountStrategy;
        this.address = builder.address;
        this.paymentMethod = builder.paymentMethod;
    }

    // ---------- GETTERS ----------

    public String getId() { return orderId; }

    public String getCustomerId() { return customerId; }

    public Map<String, Integer> getItemIdQty() { return itemIdQty; }

    public double getTotalAmount() { return totalAmount; }

    public double getDiscount() { return discount; }

    public double getFinalAmount() { return finalAmount; }

    public String getDeliveryAgentId() { return deliveryAgentId; }

    public OrderStatus getStatus() { return status; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public String getAddress() { return address; }

    public String getPaymentMethod() { return paymentMethod; }

    public String getAppliedDiscountStrategy() { return appliedDiscountStrategy; }
    public void nextState() {
        this.status = status.next();
    }

    public void setDeliveryAgentId(String deliveryAgentId) {
        this.deliveryAgentId = deliveryAgentId;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    public void cancelOrder() {
        if (status.canCancel()) {
            status = OrderStatus.CANCELLED;
        } else {
            System.out.println("Order cannot be cancelled.");
        }
    }

    public static class Builder {

        private String orderId;
        private String customerId;
        private Map<String, Integer> itemIdQty;

        private double totalAmount;
        private double discount;
        private double finalAmount;

        private String deliveryAgentId;
        private OrderStatus status = OrderStatus.PENDING;

        private LocalDateTime createdAt = LocalDateTime.now();

        private String appliedDiscountStrategy;
        private String address;
        private String paymentMethod;

        public Builder orderId(String orderId) {
            this.orderId = orderId;
            return this;
        }

        public Builder customerId(String customerId) {
            this.customerId = customerId;
            return this;
        }

        public Builder items(Map<String, Integer> itemIdQty) {
            this.itemIdQty = itemIdQty;
            return this;
        }

        public Builder totalAmount(double totalAmount) {
            this.totalAmount = totalAmount;
            return this;
        }

        public Builder discount(double discount) {
            this.discount = discount;
            return this;
        }

        public Builder finalAmount(double finalAmount) {
            this.finalAmount = finalAmount;
            return this;
        }

        public Builder deliveryAgentId(String deliveryAgentId) {
            this.deliveryAgentId = deliveryAgentId;
            return this;
        }

        public Builder status(OrderStatus status) {
            this.status = status;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder paymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
            return this;
        }

        public Builder appliedDiscountStrategy(String strategy) {
            this.appliedDiscountStrategy = strategy;
            return this;
        }

        public Order build() {
            return new Order(this);
        }
    }

    @Override
    public String toString() {
        return String.format(
                "| %-12s | %-12s | %-12s | %-12.2f | %-10.2f | %-12.2f | %-15s | %-15s | %-20s | %-30s |",
                orderId,
                customerId == null ? "-" : customerId,
                deliveryAgentId == null ? "Unassigned" : deliveryAgentId,
                totalAmount,
                discount,
                finalAmount,
                paymentMethod == null ? "-" : paymentMethod,
                status == null ? "PENDING" : status.name(),
                createdAt == null ? "-" : createdAt.toString(),
                address == null ? "-" : address
        );
    }
}