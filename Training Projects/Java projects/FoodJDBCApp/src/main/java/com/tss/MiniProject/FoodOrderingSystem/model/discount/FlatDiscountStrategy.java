package com.tss.MiniProject.FoodOrderingSystem.model.discount;

public class FlatDiscountStrategy implements DiscountStrategy {

    private final Discount discount;

    public FlatDiscountStrategy(Discount discount) {
        this.discount = discount;
    }

    @Override
    public boolean isApplicable(double total) {
        return discount.isActive()
                && total >= discount.getMinOrderAmount();
    }

    @Override
    public double applyDiscount(double total) {
        return discount.getValue();
    }

    @Override
    public String getDescription() {
        return discount.getName() + " (Flat ₹" + discount.getValue() + ")";
    }
}