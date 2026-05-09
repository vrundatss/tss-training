//package com.tss.MiniProject.FoodOrderingSystem.model.menu;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class MenuSection implements MenuComponent {
//
//    private String name;
//    private List<MenuComponent> items = new ArrayList<>();
//
//    public MenuSection(String name) {
//        this.name = name;
//    }
//
//    @Override
//    public String getName() {
//        return name;
//    }
//
//    @Override
//    public void add(MenuComponent component) {
//        items.add(component);
//    }
//
//    @Override
//    public void remove(MenuComponent component) {
//        items.remove(component);
//    }
//
//    @Override
//    public List<MenuComponent> getChildren() {
//        return items;
//    }
//
//    @Override
//    public double getPrice() {
//        return items.stream()
//                .mapToDouble(MenuComponent::getPrice)
//                .sum();
//    }
//
//    @Override
//    public void display() {
//
//        System.out.println("\n=== " + name + " ===");
//
//        for (MenuComponent item : items) {
//            item.display();
//        }
//    }
//
//    @Override
//    public boolean isAvailable() {
//        return true;
//    }
//
//    @Override
//    public void setAvailable(boolean status) {
//        // category availability usually ignored
//    }
//}