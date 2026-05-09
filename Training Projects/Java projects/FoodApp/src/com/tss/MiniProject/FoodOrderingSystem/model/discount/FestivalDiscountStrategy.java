package com.tss.MiniProject.FoodOrderingSystem.model.discount;

import com.tss.MiniProject.FoodOrderingSystem.repository.DiscountRepository;

import java.time.LocalDate;

public class FestivalDiscountStrategy implements DiscountStrategy {

    private DiscountRepository repo;

    public FestivalDiscountStrategy(DiscountRepository repo) {
        this.repo = repo;
    }

    @Override
    public double applyDiscount(double totalAmount) {

        LocalDate today = LocalDate.now();

        return repo.findAll().stream()
                .filter(d -> d.getType() == DiscountType.FESTIVAL)
                .filter(d -> d.isActive())
                .filter(d -> !today.isBefore(d.getStartDate()) && !today.isAfter(d.getEndDate()))
                .filter(d -> totalAmount >= d.getMinOrderAmount())
                .map(d -> totalAmount * d.getPercentage())
                .findFirst()
                .orElse(0.0);
    }

    @Override
    public String getDescription() {
        return "Festival Discount";
    }

    @Override
    public boolean isApplicable(double totalAmount) {

        LocalDate today = LocalDate.now();

        return repo.findAll().stream()
                .anyMatch(d ->
                        d.getType() == DiscountType.FESTIVAL &&
                                d.isActive() &&
                                !today.isBefore(d.getStartDate()) &&
                                !today.isAfter(d.getEndDate()) &&
                                totalAmount >= d.getMinOrderAmount());
    }
//    @Override
//    public boolean isApplicable(double totalAmount) {
//
//        LocalDate today = LocalDate.now();
//
//        return repo.findAll().stream()
//                .anyMatch(d ->
//                        "FESTIVAL".equalsIgnoreCase(d.getName()) &&
//                                d.isActive() &&
//                                !today.isBefore(d.getStartDate()) &&
//                                !today.isAfter(d.getEndDate()) &&
//                                totalAmount >= d.getMinOrderAmount());
//    }
}