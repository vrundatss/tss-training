package com.tss.MiniProject.FoodOrderingSystem.model.cart;

import java.time.LocalDateTime;

public class Cart {

    private int cartId;
    private String customerId;
    private LocalDateTime createdAt;

    public Cart() {}

    public Cart(int cartId, String customerId, LocalDateTime createdAt) {
        this.cartId = cartId;
        this.customerId = customerId;
        this.createdAt = createdAt;
    }

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}