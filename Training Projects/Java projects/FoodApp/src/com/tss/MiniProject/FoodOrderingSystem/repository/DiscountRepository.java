package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.data.DataStore;
import com.tss.MiniProject.FoodOrderingSystem.model.discount.Discount;
import com.tss.MiniProject.FoodOrderingSystem.model.discount.DiscountStrategy;
import java.util.concurrent.CopyOnWriteArrayList;

import java.util.List;

public class DiscountRepository {

    private final DataStore dataStore = DataStore.getInstance();

    public void addDiscount(DiscountStrategy discount) {
        dataStore.getDiscounts().add(discount);
    }

    public void removeDiscount(DiscountStrategy discount) {
        dataStore.getDiscounts().remove(discount);
    }

    public List<DiscountStrategy> getAllDiscounts() {
        return dataStore.getDiscounts();
    }

    public void clearDiscounts() {
        dataStore.getDiscounts().clear();
    }

    private final List<Discount> discounts = new CopyOnWriteArrayList<>();

    public void save(Discount discount) {
        discounts.add(discount);
    }

    public List<Discount> findAll() {
        return discounts;
    }
}