package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import java.util.List;

public interface MenuRepository {
    FoodItem findById(int id);

//    List<FoodItem> findAll();
//
//    List<FoodItem> findByCategory(int categoryId);

    void save(FoodItem item);

    void updateAvailability(int id, boolean available);
}
