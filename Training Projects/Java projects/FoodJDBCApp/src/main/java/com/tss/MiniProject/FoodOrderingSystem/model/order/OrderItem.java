package com.tss.MiniProject.FoodOrderingSystem.model.order;

public class OrderItem {

    private int orderItemId;
    private int orderId;
    private int foodItemId;

    private int quantity;
    private double price;

    private String foodName;

    public OrderItem() {
    }

    public OrderItem(int foodItemId, int quantity, double price) {
        this.foodItemId = foodItemId;
        this.quantity = quantity;
        this.price = price;
    }

    public int getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(int orderItemId) {
        this.orderItemId = orderItemId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getFoodItemId() {
        return foodItemId;
    }

    public void setFoodItemId(int foodItemId) {
        this.foodItemId = foodItemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public double getSubTotal() {
        return price * quantity;
    }
    @Override
    public String toString() {
        return foodName + " x" + quantity + " = ₹" + getSubTotal();
    }
}