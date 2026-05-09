package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.data.DataStore;
import com.tss.MiniProject.FoodOrderingSystem.exceptions.DuplicateCategoryException;
import com.tss.MiniProject.FoodOrderingSystem.exceptions.DuplicateItemException;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.MenuComponent;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.MenuSection;
//import com.tss.MiniProject.FoodOrderingSystem.model.menu.MenuItem;

import java.util.*;
import java.util.Optional;

public class MenuService {

    private final DataStore db  =DataStore.getInstance();

    public boolean isItemExists(String name){

        Optional<FoodItem> existingItem = db.getFoodItems().stream()
                .filter(item -> item.getName().equalsIgnoreCase(name))
                .findFirst();

        return existingItem.isPresent();
    }

    public void addMenuItem(FoodItem newItem)
            throws DuplicateItemException, DuplicateCategoryException {

        // Check if item already exists
        Optional<FoodItem> existingItem = db.getFoodItems().stream()
                .filter(item -> item.getName().equalsIgnoreCase(newItem.getName()))
                .findFirst();

        if (existingItem.isPresent()) {

            FoodItem item = existingItem.get();

            if (item.getName().equalsIgnoreCase(newItem.getName())) {
                throw new DuplicateItemException(newItem.getName() + " already exists...");
            }

            if (item.getCategory() != newItem.getCategory()) {
                throw new DuplicateCategoryException(
                        "Conflict ==> '" + newItem.getName() +
                                "' already exists in " + item.getCategory() +
                                ". Can't add to " + newItem.getCategory());
            }

        } else {

            // Add to list
            db.getFoodItems().add(newItem);
            // Add to Composite Menu Tree
            MenuComponent root = db.getMenuRoot();

            for (MenuComponent component : root.getChildren()) {

                if (component instanceof MenuSection) {

                    MenuSection section = (MenuSection) component;

                    if (section.getName()
                            .equalsIgnoreCase(newItem.getCategory().name())) {

                        section.add(newItem);
                        break;
                    }
                }
            }
        }
    }
    public FoodItem getItemById(String id) {

        for (FoodItem item : db.getFoodItems()) {

            if (item.getId().equalsIgnoreCase(id.trim())) {
                return item;
            }
        }

        return null;
    }

    public void toggleItemStatus(String id, boolean status) {

        FoodItem item = getItemById(id);

        if (item != null) {
            item.setAvailable(status);
        }
    }

    public List<FoodItem> listAllMenuItems() {

        List<FoodItem> items = new ArrayList<>();

        collectItems(DataStore.getInstance().getMenuRoot(), items);

        return items.stream()
                .distinct()
                .toList();
    }

    private void collectItems(MenuComponent component, List<FoodItem> items) {

        if (component instanceof FoodItem) {
            items.add((FoodItem) component);
            return;
        }

        try {
            for (MenuComponent child : component.getChildren()) {
                collectItems(child, items);
            }
        } catch (UnsupportedOperationException ignored) {}
    }
//    public List<FoodItem> listAllMenuItems() {
//        return db.getFoodItems();
//    }
}
