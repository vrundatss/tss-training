package com.tss.MiniProject.FoodOrderingSystem.model.discount;

import java.time.LocalDate;

public class PercentageDiscountStrategy implements DiscountStrategy {

    private final Discount discount;

    public PercentageDiscountStrategy(Discount discount) {
        this.discount = discount;
    }

    @Override
    public boolean isApplicable(double total) {

        LocalDate today = LocalDate.now();

        return discount.isActive()
                && total >= discount.getMinOrderAmount()
                && (discount.getValidFrom() == null || !today.isBefore(discount.getValidFrom()))
                && (discount.getValidTo() == null || !today.isAfter(discount.getValidTo()));
    }

    @Override
    public double applyDiscount(double total) {
        return (total * discount.getValue()) / 100;
    }

    @Override
    public String getDescription() {
        return discount.getName() + " (" + discount.getValue() + "% OFF)";
    }
}