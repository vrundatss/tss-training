package com.tss.MiniProject.FoodOrderingSystem.model.menu;

import com.tss.MiniProject.FoodOrderingSystem.model.Category.ItemCategoryType;

public class FoodItem implements MenuComponent {

    private String id;
    private String name;
    private double price;
    private int categoryId;
    private boolean available;


    public FoodItem( String name, double price, int categoryId) {
//        this.id = id;
        this.name = name;
        this.price = price;
        this.categoryId = categoryId;
        this.available = true;
    }

    public FoodItem() {

    }

    public String getId() {
        return id;
    }

    public int getCategoryId() {
        return categoryId;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void display() {
        if (available) {
            System.out.printf("%-20s ₹%.2f\n", name, price);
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

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public ItemCategoryType getCategory() {
        return ItemCategoryType.fromId(this.categoryId);
    }
}