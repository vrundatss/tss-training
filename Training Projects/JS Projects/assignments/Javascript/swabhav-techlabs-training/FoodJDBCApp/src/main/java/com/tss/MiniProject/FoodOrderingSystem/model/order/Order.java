package com.tss.MiniProject.FoodOrderingSystem.model.order;

import com.tss.MiniProject.FoodOrderingSystem.model.Payment.PaymentMethod;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private Integer orderId;

    private String customerId;
    private Integer discountId;
    private String deliveryAgentId;
    private int deliveryAddressId;

    private double totalAmount;
    private double finalAmount;

    private OrderStatus status;

    private LocalDateTime createdAt;

    private List<OrderItem> items = new ArrayList<>();

    // Optional runtime fields
    private PaymentMethod paymentMethod;
    private String transactionReference;

    // ----------- Constructors -----------

    public Order() {
        this.status = OrderStatus.PLACED;
        this.createdAt = LocalDateTime.now();
    }


    public Order(Integer orderId,
                 String customerId,
                 Integer discountId,
                 String deliveryAgentId,
                 int deliveryAddressId,
                 double totalAmount,
                 double finalAmount,
                 OrderStatus status,
                 LocalDateTime createdAt,
                 List<OrderItem> items,
                 String paymentMethod,
                 String transactionReference) {

        this.orderId = orderId;
        this.customerId = customerId;
        this.discountId = discountId;
        this.deliveryAgentId = deliveryAgentId;
        this.deliveryAddressId = deliveryAddressId;
        this.totalAmount = totalAmount;
        this.finalAmount = finalAmount;
        this.status = status;
        this.createdAt = createdAt;
        this.items = items != null ? items : new ArrayList<>();
        this.paymentMethod = PaymentMethod.valueOf(paymentMethod);
        this.transactionReference = transactionReference;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public Integer getDiscountId() {
        return discountId;
    }

    public void setDiscountId(Integer discountId) {
        this.discountId = discountId;
    }

    public String getDeliveryAgentId() {
        return deliveryAgentId;
    }

    public void setDeliveryAgentId(String deliveryAgentId) {
        this.deliveryAgentId = deliveryAgentId;
    }

    public int getDeliveryAddressId() {
        return deliveryAddressId;
    }

    public void setDeliveryAddressId(int deliveryAddressId) {
        this.deliveryAddressId = deliveryAddressId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    @Override
    public String toString() {

        return String.format(
                "| %-6d | %-6d | %-10s | %-10.2f | %-10.2f | %-18s | %-20s |",
                orderId,
                customerId,
                deliveryAgentId == null ? "Unassigned" : deliveryAgentId,
                totalAmount,
                finalAmount,
                status,
                createdAt
        );
    }
}


//package com.tss.MiniProject.FoodOrderingSystem.model.order;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//
//public class Order {
//
//    private int orderId;
//
//    private int customerId;
//    private Integer discountId;
//    private Integer deliveryAgentId;
//    private int deliveryAddressId;
//
//    private double totalAmount;
//    private double finalAmount;
//
//    private OrderStatus status;
//
//    private LocalDateTime createdAt;
//
//    private List<OrderItem> items = new ArrayList<>();
//
//    // Optional runtime fields
//    private String paymentMethod;
//    private String transactionReference;
//
//
//    public Order(Builder builder) {
//        this.orderId = builder.orderId;
//        this.customerId = builder.customerId;
//        this.discountId = builder.discountId;
//        this.deliveryAgentId = builder.deliveryAgentId;
//        this.deliveryAddressId = builder.deliveryAddressId;
//        this.totalAmount = builder.totalAmount;
//        this.finalAmount = builder.finalAmount;
//        this.status = builder.status;
//        this.createdAt = builder.createdAt;
//        this.items = builder.items;
//        this.paymentMethod = builder.paymentMethod;
//        this.transactionReference = builder.transactionReference;
//    }
//
//    public Order() {
//
//    }
//
//
//    public int getOrderId() {
//        return orderId;
//    }
//
//    public String getCustomerId() {
//        return customerId;
//    }
//
//    public Integer getDiscountId() {
//        return discountId;
//    }
//
//    public Integer getDeliveryAgentId() {
//        return deliveryAgentId;
//    }
//
//    public int getDeliveryAddressId() {
//        return deliveryAddressId;
//    }
//
//    public double getTotalAmount() {
//        return totalAmount;
//    }
//
//    public double getFinalAmount() {
//        return finalAmount;
//    }
//
//    public OrderStatus getStatus() {
//        return status;
//    }
//
//    public LocalDateTime getCreatedAt() {
//        return createdAt;
//    }
//
//    public List<OrderItem> getItems() {
//        return items;
//    }
//
//    public String getPaymentMethod() {
//        return paymentMethod;
//    }
//
//    public String getTransactionReference() {
//        return transactionReference;
//    }
//
//    // ----------- Business Methods -----------
//
//    public void assignDeliveryAgent(int agentId) {
//        this.deliveryAgentId = agentId;
//        this.status = OrderStatus.ASSIGNED;
//    }
//
//    public void markOutForDelivery() {
//        this.status = OrderStatus.OUT_FOR_DELIVERY;
//    }
//
//    public void markDelivered() {
//        this.status = OrderStatus.DELIVERED;
//    }
//
//    public void cancelOrder() {
//        if (status.canCancel()) {
//            this.status = OrderStatus.CANCELLED;
//        } else {
//            throw new IllegalStateException("Order cannot be cancelled at this stage");
//        }
//    }
//
//    public static class Builder {
//
//        private int orderId;
//        private int customerId;
//        private Integer discountId;
//        private Integer deliveryAgentId;
//        private int deliveryAddressId;
//
//        private double totalAmount;
//        private double finalAmount;
//
//        private OrderStatus status = OrderStatus.PLACED;
//
//        private LocalDateTime createdAt = LocalDateTime.now();
//
//        private List<OrderItem> items = new ArrayList<>();
//
//        private String paymentMethod;
//        private String transactionReference;
//
//        public Builder orderId(int orderId) {
//            this.orderId = orderId;
//            return this;
//        }
//
//        public Builder customerId(int customerId) {
//            this.customerId = customerId;
//            return this;
//        }
//
//        public Builder discountId(Integer discountId) {
//            this.discountId = discountId;
//            return this;
//        }
//
//        public Builder deliveryAgentId(Integer deliveryAgentId) {
//            this.deliveryAgentId = deliveryAgentId;
//            return this;
//        }
//
//        public Builder deliveryAddressId(int addressId) {
//            this.deliveryAddressId = addressId;
//            return this;
//        }
//
//        public Builder items(List<OrderItem> items) {
//            this.items = items;
//            return this;
//        }
//
//        public Builder totalAmount(double totalAmount) {
//            this.totalAmount = totalAmount;
//            return this;
//        }
//
//        public Builder finalAmount(double finalAmount) {
//            this.finalAmount = finalAmount;
//            return this;
//        }
//
//        public Builder paymentMethod(String method) {
//            this.paymentMethod = method;
//            return this;
//        }
//
//        public Builder transactionReference(String ref) {
//            this.transactionReference = ref;
//            return this;
//        }
//
//        public Order build() {
//            return new Order(this);
//        }
//    }
//
//
//    @Override
//    public String toString() {
//
//        return String.format(
//                "| %-6d | %-6d | %-10s | %-10.2f | %-10.2f | %-18s | %-20s |",
//                orderId,
//                customerId,
//                deliveryAgentId == null ? "Unassigned" : deliveryAgentId,
//                totalAmount,
//                finalAmount,
//                status,
//                createdAt
//        );
//    }
//}