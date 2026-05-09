package com.tss.MiniProject.FoodOrderingSystem.model.discount;

import com.tss.MiniProject.FoodOrderingSystem.repository.DiscountRepository;

public class FlatBillDiscountStrategy implements DiscountStrategy {

    private DiscountRepository repo;

    public FlatBillDiscountStrategy(DiscountRepository repo) {
        this.repo = repo;
    }

    @Override
    public double applyDiscount(double totalAmount) {

        return repo.findAll().stream()
                .filter(d->d.getType() == DiscountType.FLAT)
                .filter(d -> d.isActive())
                .filter(d -> totalAmount >= d.getMinOrderAmount())
                .map(d -> d.getFlatAmount())
                .max(Double::compareTo) // best discount
                .orElse(0.0);
    }

    @Override
    public String getDescription() {
        return "Flat Bill Discount";
    }

    @Override
    public boolean isApplicable(double totalAmount) {

        return repo.findAll().stream()
                .anyMatch(d ->
                        d.getType() == DiscountType.FLAT &&
                                d.isActive() &&
                                totalAmount >= d.getMinOrderAmount());
    }
}