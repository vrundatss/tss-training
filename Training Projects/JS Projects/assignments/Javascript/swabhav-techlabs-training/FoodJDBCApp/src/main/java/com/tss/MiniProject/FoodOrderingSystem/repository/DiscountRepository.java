package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.model.discount.Discount;

import java.util.List;
import java.time.*;

public interface DiscountRepository {
    List<Discount> findActiveDiscounts();

    void save(Discount discount);

    List<Discount> findAll();

    List<Discount> findApplicableDiscounts(double amount, LocalDate date);

    void updateStatus(int discountId, boolean active);
}
