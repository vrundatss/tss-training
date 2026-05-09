//package com.tss.MiniProject.FoodOrderingSystem.model.menu;
//
//import com.tss.MiniProject.FoodOrderingSystem.model.enums.ItemCategoryType;
//
//import java.util.List;
//
//public interface MenuItem {
//
//    String getId();
//    String getName();
//    double getPrice();
//    ItemCategoryType getCategory();
//
//    boolean isAvailable();
//    void setAvailable(boolean status);
//
//    void display();
//
//    // composite design pattern...
//    default void add(MenuItem item) {
//        throw new UnsupportedOperationException("Cannot add item to leaf");
//    }
//
//    default void remove(MenuItem item) {
//        throw new UnsupportedOperationException("Cannot remove item from leaf");
//    }
//
//    default List<MenuItem> getChildren() {
//        throw new UnsupportedOperationException("Leaf has no children");
//    }
//}

//
//
//
//
////MenuComponent (interface)
////       |
////               |
////BaseMenuComponent (abstract)
////       |
////               -----------------------
////               |                     |
////MenuItem (Leaf)      MenuSection (Composite)
////        |
////FoodItem / Combo