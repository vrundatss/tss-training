package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import com.tss.MiniProject.FoodOrderingSystem.repository.FoodItemRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.MenuRepository;

import java.util.List;

public class MenuService {

    private FoodItemRepository repo;
    private MenuRepository menuRepository;

    public MenuService(FoodItemRepository repo , MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
        this.repo = repo;
    }

    public FoodItem getItemById(int id) {

        return menuRepository.findById(id);
    }

    public void addMenuItem(FoodItem item) {

        if(repo.existsByName(item.getName())) {
            throw new RuntimeException("Item already exists");
        }

        repo.save(item);
    }

    public List<FoodItem> listAllMenuItems() {
        return repo.findAllFoodItems();
    }

    public void toggleItemStatus(int itemId, boolean status) {

        menuRepository.updateAvailability(itemId, status);

        System.out.println("Item status updated successfully.");
    }
}