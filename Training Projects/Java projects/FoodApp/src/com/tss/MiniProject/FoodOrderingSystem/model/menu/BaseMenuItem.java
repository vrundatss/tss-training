//package com.tss.MiniProject.FoodOrderingSystem.model.MenuItem;
//
//import com.tss.MiniProject.FoodOrderingSystem.model.enums.ItemCategoryType;
//
//public abstract class BaseMenuItem implements MenuItem {
//
//    protected final String id;
//    protected final String name;
//    protected final double price;
//    protected final ItemCategoryType category;
//    protected boolean available = true;
//
//    protected BaseMenuItem(String id, String name, double price,
//                           ItemCategoryType category, boolean available) {
//
//        this.id = id;
//        this.name = name;
//        this.price = price;
//        this.category = category;
//        this.available = available;
//    }
//
//    @Override
//    public String getId() {
//        return id;
//    }
//
//    @Override
//    public String getName() {
//        return name;
//    }
//
//    @Override
//    public double getPrice() {
//        return price;
//    }
//
//    @Override
//    public ItemCategoryType getCategory() {
//        return category;
//    }
//
//    @Override
//    public boolean isAvailable() {
//        return available;
//    }
//
//    @Override
//    public void setAvailable(boolean status) {
//        this.available = status;
//    }
//
//    @Override
//    public void display() {
//
//        double finalPrice = category.calculateFinalPrice(price);
//
//        System.out.printf("| %-10s | %-18s | %-15s | %-9.2f | %-9.2f |%n",
//                id,
//                name.length() > 18 ? name.substring(0, 15) + "..." : name,
//                category.name(),
//                price,
//                finalPrice
//        );
//    }
//}