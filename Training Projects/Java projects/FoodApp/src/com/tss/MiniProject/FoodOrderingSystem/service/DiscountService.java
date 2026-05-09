
package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.model.cart.Cart;
import com.tss.MiniProject.FoodOrderingSystem.model.cart.CartItem;
import com.tss.MiniProject.FoodOrderingSystem.model.discount.Discount;
import com.tss.MiniProject.FoodOrderingSystem.repository.DiscountRepository;

import java.util.List;

public class DiscountService {

    private DiscountRepository repo;

    public DiscountService(DiscountRepository repo) {
        this.repo = repo;
    }

    // get all available discounts
    public List<Discount> getAllDiscounts() {
        return repo.findAll();
    }

    // find discount by code
    public Discount getDiscountByCode(String id) {

        List<Discount> discounts = repo.findAll();

        for (Discount discount : discounts) {
            if (discount.getId().equalsIgnoreCase(id)) {
                return discount;
            }
        }

        return null;
    }

    // calculate cart total
    public double calculateCartTotal(Cart cart) {

        double total = 0;

        List<CartItem> items = cart.getItems();

        for (CartItem item : items) {
            total += item.getItem().getPrice() * item.getQuantity();
        }

        return total;
    }

    // apply discount to total
    public double applyDiscount(double total, Discount discount) {

        if (discount == null) {
            return total;
        }

        double discountAmount = (total * discount.getPercentage()) / 100;

        return total - discountAmount;
    }

    // final amount after discount
    public double calculateFinalAmount(Cart cart, String discountCode) {

        double total = calculateCartTotal(cart);

        Discount discount = getDiscountByCode(discountCode);

        if (discount != null) {
            return applyDiscount(total, discount);
        }

        return total;
    }
}
