package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.model.cart.CartItem;

import java.util.List;

public interface CartItemRepository {
    List<CartItem> findByCartId(int cartId);

    // Add item OR update quantity (UPSERT)
    void addOrUpdateItem(int cartId, int foodItemId, int quantity);

    void updateQuantity(int cartId, int foodItemId, int quantity);

    void removeItem(int cartId, int foodItemId);
    void clearCart(int cartId);
}
