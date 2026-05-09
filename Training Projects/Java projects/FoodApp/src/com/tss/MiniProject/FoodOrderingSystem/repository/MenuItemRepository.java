package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.data.DataStore;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
//import com.tss.MiniProject.FoodOrderingSystem.model.menu.MenuItem;

import java.util.concurrent.ConcurrentMap;

public class MenuItemRepository extends GenericBaseRepository<FoodItem> {

    private final DataStore dataStore = DataStore.getInstance();

    @Override
    protected ConcurrentMap<String, FoodItem> getStore() {
        return (ConcurrentMap<String, FoodItem>) dataStore.getFoodItems();
    }

    @Override
    protected String getId(FoodItem item) {
        return item.getId();
    }
}