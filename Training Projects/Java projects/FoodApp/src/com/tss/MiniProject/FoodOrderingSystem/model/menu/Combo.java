package com.tss.MiniProject.FoodOrderingSystem.model.menu;

import java.util.ArrayList;
import java.util.List;

public class Combo implements MenuComponent {

    private String name;
    private List<MenuComponent> items = new ArrayList<>();
    private boolean available;

    public Combo(String name) {
        this.name = name;
        this.available  = true;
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
    public String getName() {
        return name;
    }

    @Override
    public void display() {

        System.out.println("\nCombo: " + name);

        for (MenuComponent item : items) {
            item.display();
        }

        System.out.printf("Combo Price: ₹%.2f\n", getPrice());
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


//package com.tss.MiniProject.FoodOrderingSystem.model.menu;
//import com.tss.MiniProject.FoodOrderingSystem.model.enums.ItemCategoryType;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class Combo extends AbstractMenuItem {
//
//    private final List<MenuItem> items = new ArrayList<>();
//    private final List<String> includedItemIds;
//
//
//    private Combo(Builder b) {
//        super(b.id, b.name, b.price, ItemCategoryType.COMBO ,b.available);
//        this.includedItemIds = b.includedItemIds != null ? b.includedItemIds : new ArrayList<>();
//    }
//
//    public List<String> getIncludedItemIds() {
//        return includedItemIds;
//    }
//
//    public static class Builder {
//        private String id;
//        private String name;
//        private double price;
////        private int stock;
//        private boolean available = true;
//        private List<String> includedItemIds;
//
//        public Builder id(String id) { this.id = id; return this; }
//        public Builder name(String name) { this.name = name; return this; }
//        public Builder price(double price) { this.price = price; return this; }
////        public Builder stock(int stock) { this.stock = stock; return this; }
//        public Builder available(boolean available) { this.available = available; return this; }
//        public Builder includedItemIds(List<String> ids) { this.includedItemIds = ids; return this; }
//
//        public Combo build() { return new Combo(this); }
//    }
//
//    public void addItem(MenuItem item) {
//        items.add(item);
//    }
//
//    public void removeItem(MenuItem item) {
//        items.remove(item);
//    }
//
//    public List<MenuItem> getItems() {
//        return items;
//    }
//
//     @Override
//     public Double getPrice() {
//         return items.stream().mapToDouble(MenuItem::getPrice).sum();
//     }
//
//    @Override
//    public void display() {
//        System.out.println("\nCombo: " + getName());
//        for (MenuItem item : items) {
//            item.display();
//        }
//        System.out.printf("Combo Price: %.2f%n", getPrice() + " rs.");
//    }
//
//}