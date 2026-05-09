package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.model.discount.*;
import com.tss.MiniProject.FoodOrderingSystem.repository.DiscountRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.Impl.DiscountRepositoryImpl;
import java.util.*;
import java.time.*;

public class DiscountService {

    private final DiscountRepository repo ;

    public DiscountService(DiscountRepository repo) {
        this.repo = repo;
    }


    public List<DiscountStrategy> getApplicableDiscounts(double total) {

        List<DiscountStrategy> strategies = new ArrayList<>();

        List<Discount> discounts = repo.findActiveDiscounts();

        for (Discount d : discounts) {

            DiscountStrategy strategy;

            if (d.getType() == DiscountType.FLAT) {
                strategy = new FlatDiscountStrategy(d);
            } else {
                strategy = new PercentageDiscountStrategy(d);
            }

            if (strategy.isApplicable(total)) {
                strategies.add(strategy);
            }
        }

        return strategies;
    }

    public void addDiscount(Discount discount) {
        repo.save(discount);
    }

    public List<Discount> getAllDiscounts() {
        return repo.findAll();
    }


    public void toggleDiscount(int discountId, boolean active) {
        repo.updateStatus(discountId, active);
    }
}