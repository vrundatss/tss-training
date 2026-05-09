package com.tss.MiniProject.FoodOrderingSystem.model.cart;

import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
//import com.tss.MiniProject.FoodOrderingSystem.model.menu.MenuItem;

public class CartItem {
    private FoodItem item;
    private int quantity;

    public CartItem(FoodItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }
    public double getSubTotal() {
        return item.getPrice() * quantity;
    }

    public FoodItem getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) { this.quantity = quantity; }
}
