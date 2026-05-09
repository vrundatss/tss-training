package com.tss.MiniProject.FoodOrderingSystem.model.MenuItem.decorator;

import com.tss.MiniProject.FoodOrderingSystem.model.MenuItem.MenuItem;

public abstract class MenuItemDecorator implements MenuItem {
    final MenuItem item;

    public MenuItemDecorator(MenuItem item) {
        this.item = item;
    }

    @Override
    public String getName() {
        return item.getName();
    }

    @Override
    public Double getPrice() {
        return item.getPrice();
    }

    @Override
    public void display() {
        System.out.printf("- %-25s : %.2f%n", getName(), getPrice());
    }

    @Override
    public boolean isAvailable() {
        return true;
    }
}
