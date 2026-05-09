package com.tss.MiniProject.FoodOrderingSystem.model.menu;

import com.tss.MiniProject.FoodOrderingSystem.model.enums.ItemCategoryType;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.MenuComponent;

public class FoodItem implements MenuComponent {

    private String id;
    private String name;
    private double price;
    private ItemCategoryType category;
    private boolean available;

    public FoodItem(String id, String name, double price, ItemCategoryType category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.available = true;
    }

    public String getId() {
        return id;
    }

    public ItemCategoryType getCategory() {
        return category;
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
        System.out.printf("%-20s ₹%.2f\n", name, price);
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public void setAvailable(boolean status) {
        available =  status;
    }

}

//package com.tss.MiniProject.FoodOrderingSystem.model.MenuItem;
//
//import com.tss.MiniProject.FoodOrderingSystem.model.enums.ItemCategoryType;
//
//public class FoodItem extends AbstractMenuItem {
//
//    private FoodItem(Builder b) {
//        super(b.id, b.name, b.price, b.category , b.isAvailable);
//    }
//
//    public static class Builder {
//        private String id;
//        private String name;
//        private double price;
////        private int stock;
//        private ItemCategoryType category;
//        private boolean isAvailable;
//
//        public Builder id(String id) { this.id = id; return this; }
//        public Builder name(String name) { this.name = name; return this; }
//        public Builder price(double price) { this.price = price; return this; }
////        public Builder stock(int stock) { this.stock = stock; return this; }
//        public Builder category(ItemCategoryType category) { this.category = category; return this; }
//        public Builder isAvailable(boolean isAvailable) { this.isAvailable = isAvailable; return this; }
//
//        public FoodItem build() {
//            return new FoodItem(this);
//        }
//    }
//}