package com.tss.MiniProject.FoodOrderingSystem.model.menu;

import java.util.List;

public interface MenuComponent {

    String getName();

    double getPrice();

    void display();

    boolean isAvailable();
    void setAvailable(boolean status);

    default void add(MenuComponent component) {
        throw new UnsupportedOperationException();
    }

    default void remove(MenuComponent component) {
        throw new UnsupportedOperationException();
    }

    default List<MenuComponent> getChildren() {
        throw new UnsupportedOperationException();
    }
}