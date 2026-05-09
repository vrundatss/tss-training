package com.tss.MiniProject.FoodOrderingSystem.model.discount;

import com.tss.MiniProject.FoodOrderingSystem.repository.DiscountRepository;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class DayBasedDiscountStrategy implements DiscountStrategy {

    private DiscountRepository repo;

    public DayBasedDiscountStrategy(DiscountRepository repo) {
        this.repo = repo;
    }

    @Override
    public double applyDiscount(double totalAmount) {

        DayOfWeek today = LocalDate.now().getDayOfWeek();

        return repo.findAll().stream()
                .filter(d -> d.getType() == DiscountType.DAY_BASED)
                .filter(d -> d.isActive())
                .filter(d -> d.getDayOfWeek() == today)
                .filter(d -> totalAmount >= d.getMinOrderAmount())
                .map(d -> totalAmount * d.getPercentage())
                .findFirst()
                .orElse(0.0);
    }

    @Override
    public String getDescription() {
        return "Day Based Discount";
    }

    @Override
    public boolean isApplicable(double totalAmount) {
        DayOfWeek today = LocalDate.now().getDayOfWeek();

        return repo.findAll().stream()
                .anyMatch(d ->
                        "DAY_BASED".equalsIgnoreCase(d.getName()) &&
                                d.isActive() &&
                                d.getDayOfWeek() == today &&
                                totalAmount >= d.getMinOrderAmount());
    }
}