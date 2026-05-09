//package com.tss.MiniProject.FoodOrderingSystem.model.menu;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class Combo implements MenuComponent {
//
//    private String name;
//    private List<MenuComponent> items = new ArrayList<>();
//
//    public Combo(String name) {
//        this.name = name;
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
//                .sum() * 0.9;
//    }
//
//    @Override
//    public String getName() {
//        return name;
//    }
//
//    @Override
//    public void display() {
//
//        System.out.println("\nCombo: " + name);
//
//        for (MenuComponent item : items) {
//            item.display();
//        }
//
//        System.out.printf("Combo Price: ₹%.2f\n", getPrice());
//    }
//
//    @Override
//    public boolean isAvailable() {
//        return true;
//    }
//
//    @Override
//    public void setAvailable(boolean status) {}
//}