
package com.tss.MiniProject.FoodOrderingSystem.data;

import com.tss.MiniProject.FoodOrderingSystem.model.enums.ItemCategoryType;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.Combo;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.MenuComponent;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.MenuSection;

import java.util.UUID;

public class MenuInitializer {

    public static void loadDefaultMenu() {

        DataStore db = DataStore.getInstance();

        // Prevent duplicate initialization
        if (db.getMenuRoot() != null) return;

        MenuSection rootMenu = new MenuSection("Restaurant Menu");

        // ---------- SECTIONS ----------
        MenuSection chinese = new MenuSection("Chinese");
        MenuSection punjabi = new MenuSection("Punjabi");
        MenuSection southIndian = new MenuSection("South Indian");
        MenuSection gujarati = new MenuSection("Gujarati");
        MenuSection italian = new MenuSection("Italian");
        MenuSection mexican = new MenuSection("Mexican");
        MenuSection fastFood = new MenuSection("Fast Food");
        MenuSection dessert = new MenuSection("Dessert");
        MenuSection beverage = new MenuSection("Beverage");
        MenuSection combos = new MenuSection("Combos");


        // ---------- FOOD ITEMS ----------

        String autoId = "ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();

        FoodItem manchurian = new FoodItem( "ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase(),
                "Manchurian", 220 , ItemCategoryType.CHINESE);
        FoodItem paneer = new FoodItem("ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase(),
                "Paneer Butter Masala", 260 , ItemCategoryType.PUNJABI);
        FoodItem idli = new FoodItem("ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase(),
                "Idli Sambar", 180 , ItemCategoryType.SOUTH_INDIAN);
        FoodItem thali = new FoodItem("ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase(),
                "Gujarati Thali", 200 , ItemCategoryType.GUJARATI);
        FoodItem pasta = new FoodItem("ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase(),
                "Pasta Alfredo", 300 , ItemCategoryType.ITALIAN);
        FoodItem tacos = new FoodItem("ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase(),
                "Tacos", 250 , ItemCategoryType.MEXICAN);
        FoodItem burger = new FoodItem("ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase(),
                "Veg Burger", 150 , ItemCategoryType.FAST_FOOD);
        FoodItem lavaCake = new FoodItem("ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase(),
                "Chocolate Lava Cake", 180 , ItemCategoryType.DESSERT);
        FoodItem softDrink = new FoodItem("ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase(),
                "Soft Drink", 120 , ItemCategoryType.BEVERAGE);

        // ---------- ADD TO SECTIONS ----------
        chinese.add(manchurian);
        punjabi.add(paneer);
        southIndian.add(idli);
        gujarati.add(thali);
        italian.add(pasta);
        mexican.add(tacos);
        fastFood.add(burger);
        dessert.add(lavaCake);
        beverage.add(softDrink);

        // ---------- COMBOS ----------
        Combo punjabiCombo = new Combo("Punjabi Combo");
        punjabiCombo.add(paneer);
        punjabiCombo.add(new FoodItem("ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase(),
                "Butter Naan", 60 , ItemCategoryType.PUNJABI));
        punjabiCombo.add(new FoodItem("ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase(),
                "Sweet Lassi", 80 , ItemCategoryType.PUNJABI));

        Combo italianCombo = new Combo("Italian Combo");
        italianCombo.add(pasta);
        italianCombo.add(new FoodItem("ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase(),
                "Garlic Bread", 90 , ItemCategoryType.ITALIAN));
        italianCombo.add(softDrink);

        Combo fastFoodCombo = new Combo("Fast Food Combo");
        fastFoodCombo.add(burger);
        fastFoodCombo.add(new FoodItem("ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase(),
                "French Fries", 90 , ItemCategoryType.FAST_FOOD));
        fastFoodCombo.add(softDrink);

        combos.add(punjabiCombo);
        combos.add(italianCombo);
        combos.add(fastFoodCombo);

        // ---------- BUILD MENU TREE ----------
        rootMenu.add(chinese);
        rootMenu.add(punjabi);
        rootMenu.add(southIndian);
        rootMenu.add(gujarati);
        rootMenu.add(italian);
        rootMenu.add(mexican);
        rootMenu.add(fastFood);
        rootMenu.add(dessert);
        rootMenu.add(beverage);
        rootMenu.add(combos);

        // Save root menu in datastore
        db.setMenuRoot(rootMenu);

        System.out.println("Default Menu Loaded Successfully.");
    }
}



//package com.tss.MiniProject.FoodOrderingSystem.data;
//
//import com.tss.MiniProject.FoodOrderingSystem.model.MenuItem.FoodItem;
//import com.tss.MiniProject.FoodOrderingSystem.model.MenuItem.MenuItem;
//import com.tss.MiniProject.FoodOrderingSystem.model.enums.ItemCategoryType;
//
//import java.util.List;
//import java.util.UUID;
//
//public class MenuInitializer {
//
//    public static void loadDefaultMenu() {
//        final DataStore db = DataStore.getInstance();
//        List<MenuItem> menuItems = db.getMenuItems();
//
//        // prevent duplicates if menu already loaded
//        if (!menuItems.isEmpty()) return;
//
//        java.util.function.BiFunction<String, ItemCategoryType, FoodItem> item = (name, category) ->
//                new FoodItem.Builder()
//                        .id("ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase())
//                        .name(name)
//                        .price(choosePrice(category))
//                        .category(category)
//                        .isAvailable(true)
//                        .build();
//
//        // ---------- CHINESE ----------
////        menuItems.add(item.apply("Veg Hakka Noodles", ItemCategoryType.CHINESE));
//        menuItems.add(item.apply("Manchurian", ItemCategoryType.CHINESE));
//
//        // ---------- PUNJABI ----------
//        menuItems.add(item.apply("Paneer Butter Masala", ItemCategoryType.PUNJABI));
////        menuItems.add(item.apply("Dal Makhani", ItemCategoryType.PUNJABI));
//
//        // ---------- SOUTH INDIAN ----------
////        menuItems.add(item.apply("Masala Dosa", ItemCategoryType.SOUTH_INDIAN));
//        menuItems.add(item.apply("Idli Sambar", ItemCategoryType.SOUTH_INDIAN));
//
//        // ---------- GUJARATI ----------
//        menuItems.add(item.apply("Gujarati Thali", ItemCategoryType.GUJARATI));
////        menuItems.add(item.apply("Dhokla", ItemCategoryType.GUJARATI));
//
//        // ---------- ITALIAN ----------
//        menuItems.add(item.apply("Pasta Alfredo", ItemCategoryType.ITALIAN));
////        menuItems.add(item.apply("Garlic Bread", ItemCategoryType.ITALIAN));
//
//        // ---------- MEXICAN ----------
//        menuItems.add(item.apply("Tacos", ItemCategoryType.MEXICAN));
////        menuItems.add(item.apply("Nachos", ItemCategoryType.MEXICAN));
//
//        // ---------- FAST FOOD ----------
//        menuItems.add(item.apply("Veg Burger", ItemCategoryType.FAST_FOOD));
////        menuItems.add(item.apply("French Fries", ItemCategoryType.FAST_FOOD));
//
//        // ---------- DESSERT ----------
//        menuItems.add(item.apply("Chocolate Lava Cake", ItemCategoryType.DESSERT));
////        menuItems.add(item.apply("Brownie with Ice Cream", ItemCategoryType.DESSERT));
//
//        // ---------- BEVERAGE ----------
////        menuItems.add(item.apply("Cold Coffee", ItemCategoryType.BEVERAGE));
//        menuItems.add(item.apply("Soft Drink", ItemCategoryType.BEVERAGE));
//
//        // ---------- CATEGORY-WISE COMBOS ----------
//        menuItems.add(item.apply("Punjabi Combo (Paneer Butter Masala + Naan + Lassi)", ItemCategoryType.COMBO));
//        menuItems.add(item.apply("Italian Combo (Pizza + Garlic Bread + Drink)", ItemCategoryType.COMBO));
//        menuItems.add(item.apply("Fast Food Combo (Burger + Fries + Coke)", ItemCategoryType.COMBO));
//
//        System.out.println("Default Menu Loaded: " + menuItems.size() + " items.");
//    }
//
//    private static double choosePrice(ItemCategoryType cat) {
//        return switch (cat) {
//            case CHINESE -> 220.0;
//            case PUNJABI -> 260.0;
//            case SOUTH_INDIAN -> 180.0;
//            case GUJARATI -> 200.0;
//            case ITALIAN -> 300.0;
//            case MEXICAN -> 250.0;
//            case FAST_FOOD -> 150.0;
//            case DESSERT -> 180.0;
//            case BEVERAGE -> 120.0;
//            case COMBO -> 550.0;
//        };
//    }
//}