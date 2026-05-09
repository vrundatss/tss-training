package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.model.cart.Cart;
import com.tss.MiniProject.FoodOrderingSystem.model.cart.CartItem;
import com.tss.MiniProject.FoodOrderingSystem.repository.CartItemRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.CartRepository;

import java.util.List;

public class CartService {

    private CartRepository cartRepo;
    private CartItemRepository cartItemRepo;

    public CartService(CartRepository cartRepo,
                       CartItemRepository cartItemRepo) {
        this.cartRepo = cartRepo;
        this.cartItemRepo = cartItemRepo;
    }

    // Get or create cart
    public Cart getOrCreateCart(String customerId) {

        Cart cart = cartRepo.findByCustomerId(Integer.parseInt(customerId));

        if (cart == null) {
            int cartId = cartRepo.createCart(customerId);
            cart = new Cart();
            cart.setCartId(cartId);
            cart.setCustomerId(customerId);
        }

        return cart;
    }

    public List<CartItem> viewCart(String customerId) {

        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer ID cannot be null or empty");
        }

        try {
            return cartRepo.viewCart(customerId);
        } catch (Exception e) {
            throw new RuntimeException("Error retrieving cart items", e);
        }
    }

    public void addItem(String customerId, int foodItemId, int quantity) {

        Cart cart = getOrCreateCart(customerId);

        cartItemRepo.addOrUpdateItem(
                cart.getCartId(),
                foodItemId,
                quantity
        );
    }

    // to Update quantity
    public void updateItem(String customerId, int foodItemId, int quantity) {

        Cart cart = getOrCreateCart(customerId);

        cartItemRepo.updateQuantity(
                cart.getCartId(),
                foodItemId,
                quantity
        );
    }

    public void removeItem(String customerId, int foodItemId) {

        Cart cart = getOrCreateCart(customerId);

        cartItemRepo.removeItem(
                cart.getCartId(),
                foodItemId
        );
    }

    public void clearCart(String customerId) {

        Cart cart = getOrCreateCart(customerId);

        cartItemRepo.clearCart(cart.getCartId());
    }
}