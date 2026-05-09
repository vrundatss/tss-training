package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.model.User.AbstractUser;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import java.util.List;

public interface FoodItemRepository {
    boolean existsByName(String name);
    void save(FoodItem item);
    List<FoodItem> findAllFoodItems();

    double findPriceById(int foodItemId);

    FoodItem findById(int foodItemId);
}
