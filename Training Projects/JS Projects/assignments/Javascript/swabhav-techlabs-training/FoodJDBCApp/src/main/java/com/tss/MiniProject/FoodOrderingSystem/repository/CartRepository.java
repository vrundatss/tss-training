package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.model.cart.Cart;
import com.tss.MiniProject.FoodOrderingSystem.model.cart.CartItem;

import java.util.List;

public interface CartRepository {
    Cart findByCustomerId(int customerId);

    int createCart(String customerId);

    List<CartItem> viewCart(String customerId);
}
