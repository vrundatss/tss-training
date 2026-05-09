package com.tss.MiniProject.FoodOrderingSystem.model.menu;

import java.util.ArrayList;
import java.util.List;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.MenuComponent;

public class MenuSection implements MenuComponent {

    private String name;
    private List<MenuComponent> items = new ArrayList<>();
    private boolean available;

    public MenuSection(String name) {
        this.name = name;
        this.available = true;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void add(MenuComponent component) {
        items.add(component);
    }

    @Override
    public void remove(MenuComponent component) {
        items.remove(component);
    }

    @Override
    public List<MenuComponent> getChildren() {
        return items;
    }

    @Override
    public double getPrice() {
        return items.stream()
                .mapToDouble(MenuComponent::getPrice)
                .sum();
    }

    @Override
    public void display() {

        System.out.println("\n=== " + name + " ===");

        for (MenuComponent item : items) {
            item.display();
        }
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public void setAvailable(boolean status) {
        this.available = status;
    }
}