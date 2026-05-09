package com.tss.MiniProject.FoodOrderingSystem.model.cart;

import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;

public class CartItem {

    private int cartItemId;
    private int cartId;
    private int foodItemId;
    private int quantity;

    // Optional (for display only)
    private String foodName;
    private double price;

    private FoodItem food;
    private Double subTotal;

    public CartItem() {}

    public CartItem(int cartItemId, int cartId, int foodItemId, int quantity) {
        this.cartItemId = cartItemId;
        this.cartId = cartId;
        this.foodItemId = foodItemId;
        this.quantity = quantity;
    }


    public int getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(int cartItemId) {
        this.cartItemId = cartItemId;
    }

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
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

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getSubTotal() {
        return price * quantity;
    }


    public void setItem(FoodItem food) {
        this.food = food;
    }

    public FoodItem getFood() {
        return food;
    }

    public void setSubtotal(double subtotal) {
        this.subTotal = subtotal;
    }
}