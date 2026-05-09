package com.tss.MiniProject.FoodOrderingSystem.controller;

import com.tss.MiniProject.FoodOrderingSystem.exceptions.DuplicateCategoryException;
import com.tss.MiniProject.FoodOrderingSystem.exceptions.DuplicateItemException;
import com.tss.MiniProject.FoodOrderingSystem.exceptions.ResourceNotFoundException;
import com.tss.MiniProject.FoodOrderingSystem.model.User.UserRole;
import com.tss.MiniProject.FoodOrderingSystem.model.discount.Discount;
import com.tss.MiniProject.FoodOrderingSystem.model.discount.DiscountType;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import com.tss.MiniProject.FoodOrderingSystem.model.Category.ItemCategoryType;
import com.tss.MiniProject.FoodOrderingSystem.model.order.Order;
import com.tss.MiniProject.FoodOrderingSystem.util.ValidationUtil;

import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class AdminController {

    private final AppFacade facade;
    private final Scanner sc;

    public AdminController(AppFacade facade, Scanner sc) {
        this.facade = facade;
        this.sc = sc;
    }

    void handleAdminAuth(AppFacade facade) {

        System.out.print("Username: ");
        String username = sc.next();

        System.out.print("Password: ");
        String password = sc.next();

        try {
            facade.getAuthService().login(UserRole.ADMIN, username, password);

            System.out.println("Admin login successful!");

            showMenu();

        } catch (Exception e) {
            System.out.println("Login failed: " + e.getMessage());
        }
    }

    public void showMenu() {
        sc.nextLine();
        while (true) {
            System.out.println("\n========= ADMIN MAIN PANEL =========");
            System.out.println("1. View List of All Delivery Agents");
            System.out.println("2. View List of All Customers");
            System.out.println("3. Category Management");
            System.out.println("4. Menu Management");
            System.out.println("5. Order Management & History");
            System.out.println("6. Discount Management");
            System.out.println("7. Reports & Analytics");
            System.out.println("8. Financials (Revenue & Payouts)");
            System.out.println("0. EXIT TO MAIN SWITCH");
            System.out.print("Selection: ");

            int choice = ValidationUtil.getValidInt(sc , "choice" , 0);
            if (choice == 0) break;

            switch (choice) {
                case 1 -> listOfAgents();
                case 2 -> listOfCustomers();
                case 3 -> categorySubMenu();
                case 4 -> menuSubMenu();
                case 5 -> orderSubMenu();
                case 6 -> discountSubMenu();
                case 7 -> analyticsSubMenu();
                case 8 -> financialSubMenu();
                default -> System.out.println("Invalid Selection.");
            }
        }
    }

    // --- 1. AGENT ---

    private void listOfAgents(){
        System.out.println("\n--- DELIVERY AGENT LIST ---");
        System.out.println("=".repeat(140));

        System.out.printf("| %-10s | %-15s | %-12s | %-20s | %-12s | %-12s | %-10s | %-10s | %-10s |%n",
                "ID", "NAME", "PASSWORD", "EMAIL", "PHONE", "VEHICLE", "AVAILABLE", "EARNINGS", "TOTAL");
        System.out.println("=".repeat(140));

        facade.getAdminService().listAllAgents().forEach(System.out::println);

        System.out.println("=".repeat(140));
    }

    // --- 2. CUSTOMER SUBMENU ---

    private void listOfCustomers(){
        System.out.println("\n--- CUSTOMER LIST ---");
        System.out.println("=".repeat(80));
        System.out.printf("| %-10s | %-15s | %-12s | %-20s | %-10s |%n",
                "ID", "NAME", "USERNAME", "EMAIL", "PHONE");
        System.out.println("=".repeat(80));

        facade.getAdminService().listCustomers().forEach(System.out::println);

        System.out.println("=".repeat(80));
    }

    // --- 3. CATEGORY SUBMENU ---
    private void categorySubMenu() {
        while (true) {
            System.out.println("\n--- CATEGORY MANAGEMENT ---");
            System.out.println("1. View All Categories");
            System.out.println("2. Add Category");
            System.out.println("0. BACK");
            System.out.print("Choice: ");

            int choice = ValidationUtil.getValidInt(sc , "choice" , 0);
            if (choice == 0) break;

            switch (choice) {
                case 1 -> facade.getAdminService().listCategories();

                case 2 -> handleAddCategory();

            }
        }
    }

    private void handleAddCategory() {
        System.out.print("Enter New Category Name: ");
        String newCat = ValidationUtil.getValidString(sc , "Category").toUpperCase();

        try {
            facade.getAdminService().addCategory(newCat);

            System.out.println("Category " + newCat + " successfully added to system.");
        } catch (DuplicateCategoryException e) {
            System.err.println(e.getMessage());
        } catch (Exception e) {
            System.err.println("exception occurred while adding category...");
        }
    }

    // --- 4. MENU SUBMENU ---
    private void menuSubMenu() {
        while (true) {
            System.out.println("\n--- MENU MANAGEMENT ---");
            System.out.println("1. Add Menu Item");
            System.out.println("2. View Current Menu");
            System.out.println("3. Manage Item Availability");
            System.out.println("0. BACK");
            System.out.print("Choice: ");

            int choice = ValidationUtil.getValidInt(sc , "choice" , 0);
            if (choice == 0) break;

            switch (choice) {
                case 1 -> handleAddItem();
                case 2 -> viewCurrentMenuForAdmin();
                case 3 -> manageItemAvailability();
            }
        }
    }

    private void handleAddItem(){
        System.out.println("\n--- Add New Food Item ---");

        System.out.print("Enter Item Name: ");
        String name = ValidationUtil.getValidString(sc, "Item Name");

//        if(facade.getMenuService().isItemExists(name)) {
//            System.out.println(name + " already exists... Can't add duplicate item.");
//            return;
//        }

        System.out.print("Enter Base Price: ");
        double price = ValidationUtil.getValidDouble(sc, "Price");

        System.out.println("\nSelect Category:");
//        facade.getAdminService().listCategories();
        ItemCategoryType[] categories = ItemCategoryType.values();
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i].name());
        }

        System.out.print("Choice (1-" + categories.length + "): ");
        int catChoice = ValidationUtil.getValidInt(sc , "Category choice" , 1);
        ItemCategoryType category = (catChoice > 0 && catChoice <= categories.length)
                ? categories[catChoice - 1]
                : ItemCategoryType.FAST_FOOD;

//        String autoId = "ITEM-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();

        FoodItem newItem = new FoodItem(name,price, category.getId());


        try {
            facade.getMenuService().addMenuItem(newItem);
            System.out.println("\nItem successfully added with generated ID: " + newItem.getId());
        }catch ( DuplicateCategoryException e){
            System.out.println(e.getMessage());
        }
    }

    private void viewCurrentMenuForAdmin() {

        List<FoodItem> menu = facade.getMenuService().listAllMenuItems();

        if (menu.isEmpty()) {
            System.out.println("\nMenu is currently empty. Add items first.");
            return;
        }

        System.out.println("\n" + "=".repeat(85));

        System.out.printf("| %-10s | %-20s | %-15s | %-12s |%n",
                "ID", "ITEM NAME", "CATEGORY", "PRICE");

        System.out.println("-".repeat(85));

        for (FoodItem item : menu) {

            System.out.printf("| %-10s | %-20s | %-15s | ₹%-10.2f |%n",
                    item.getId(),
                    item.getName(),
                    item.getCategory(),
                    item.getPrice());
        }

        System.out.println("=".repeat(85));
    }

    private void manageItemAvailability() {

        System.out.println("\n--- MANAGE ITEM AVAILABILITY ---");
        System.out.print("Enter Item ID: ");

        int id = ValidationUtil.getValidInt(sc , " item id" , 0);

        FoodItem item = facade.getMenuService().getItemById(id);

        if (item != null) {

            boolean currentStatus = item.isAvailable();
            String statusText = currentStatus ? "VISIBLE" : "HIDDEN";
            String actionText = currentStatus ? "HIDE (Disable)" : "SHOW (Enable)";

            System.out.println("Item: " + item.getName());
            System.out.println("Current Status: [" + statusText + "]");
            System.out.print("Are you sure you want to " + actionText + " this item? (yes/no): ");

            if (ValidationUtil.getValidBoolean(sc)) {

                facade.getMenuService().toggleItemStatus(Integer.parseInt(item.getId()), !currentStatus);

                System.out.println("\u001B[32mSuccess : Item is now "
                        + (!currentStatus ? "VISIBLE" : "HIDDEN") + ".\u001B[0m");

            } else {
                System.out.println("Operation cancelled.");
            }

        } else {
            System.out.println("\u001B[31mException : Item ID not found.\u001B[0m");
        }
    }

    // --- 5. ORDER SUBMENU ---
    private void orderSubMenu() {
        while (true) {
            System.out.println("\n--- ORDER MANAGEMENT ---");
            System.out.println("1. View All Orders" +
                    "\n2. Assign Agent to Pending Order" +
                    "\n0. BACK");

            int choice = ValidationUtil.getValidInt(sc , "choice" , 0);
            if (choice == 0) break;
            switch (choice) {
                case 1 -> viewAllOrders();
                case 2 ->{

                    viewAllOrders();

                    System.out.print("Enter Order ID to assign: ");
                    int oid = ValidationUtil.getValidInt(sc , "Order ID" , 1);
                    facade.getOrderService().assignOrder(oid);

                }

            }
        }
    }

    private void viewAllOrders() {
        System.out.println("\n--- ORDER LIST ---");
        System.out.println("=".repeat(120));

        System.out.printf("| %-6s | %-12s | %-12s | %-12s | %-10s | %-12s | %-12s | %-20s |%n",
                "ID", "CUSTOMER", "AGENT", "TOTAL", "DISCOUNT", "FINAL AMT", "STATUS", "CREATED AT");

        System.out.println("=".repeat(120));

        List<Order> orders = facade.getOrderService().viewAllOrders();

        if (orders.isEmpty()) {
            System.out.println("| No orders found.".repeat(1));
        } else {
            for (Order o : orders) {

                System.out.printf("| %-6s | %-12s | %-12s | %-12.2f | %-10s | %-12.2f | %-12s | %-20s |%n",
                        o.getOrderId(),
                        o.getCustomerId(),
                        o.getDeliveryAgentId() != null ? o.getDeliveryAgentId() : "N/A",
                        o.getTotalAmount(),
                        o.getDiscountId() != null ? o.getDiscountId() : "N/A",
                        o.getFinalAmount(),
                        o.getStatus(),
                        o.getCreatedAt()
                );
            }
        }

        System.out.println("=".repeat(120));
    }

    // --- 6. DISCOUNT SUBMENU ---
    private void discountSubMenu() {

        while (true) {
            System.out.println("\n--- DISCOUNT MANAGEMENT ---");
            System.out.println("1. View All Discounts");
            System.out.println("2. Add Discount");
            System.out.println("3. Activate/Deactivate Discount");
            System.out.println("0. BACK");

            int choice = ValidationUtil.getValidInt(sc, "choice", 0);
            if (choice == 0) break;

            switch (choice) {
                case 1 -> viewDiscounts();
                case 2 -> addDiscount();
                case 3 -> toggleDiscount();
            }
        }
    }

    private void viewDiscounts() {

        List<Discount> list = facade.getDiscountService().getAllDiscounts();

        System.out.println("\n--- DISCOUNTS ---");

        for (Discount d : list) {
            System.out.println(
                    d.getId() + " | " +
                            d.getName() + " | " +
                            d.getType() + " | ₹" +
                            d.getValue() + " | Active: " +
                            d.isActive()
            );
        }
    }

    private void addDiscount() {

        try {
            sc.nextLine();

            System.out.print("Discount Name: ");
            String name = sc.nextLine();

            System.out.print("Type (FLAT/PERCENTAGE): ");
            String type = sc.nextLine();

            System.out.print("Value: ");
            double value = sc.nextDouble();

            System.out.print("Min Order Amount: ");
            double min = sc.nextDouble();

            Discount d = new Discount();
            d.setName(name);
            d.setType(DiscountType.valueOf(type.toUpperCase()));
            d.setValue(value);
            d.setMinOrderAmount(min);

            facade.getDiscountService().addDiscount(d);

            System.out.println("Discount added successfully!");

        } catch (Exception e) {
            System.out.println("Error while adding discount: " + e.getMessage());
        }
    }

    private void toggleDiscount() {

        System.out.print("Enter Discount ID: ");
        int id = ValidationUtil.getValidInt(sc , "Discount ID" , 0);

        System.out.print("Activate? (true/false): ");
        boolean active = ValidationUtil.getValidBoolean(sc);

        facade.getDiscountService().toggleDiscount(id, active);

        System.out.println("Discount status updated!...");
    }

    // --- 7. ANALYTICS SUBMENU ---
    private void analyticsSubMenu() {
        while (true) {
            System.out.println("\n--- REPORTS & ANALYTICS ---");
            System.out.println("1. Top Selling Items\n2. Top Frequent Customers\n0. BACK");
            int choice = ValidationUtil.getValidInt(sc , "choice" , 0);
            if (choice == 0) break;
            switch (choice) {
                case 1 -> facade.getOrderService().getMostFrequentItems(5)
                        .forEach(e ->
                        System.out.println(e.getKey() + " : " + e.getValue() + " (Qty)"));

                case 2 -> facade.getOrderService().getMostFrequentCustomers(5)
                        .forEach(e ->
                        System.out.println("Customer ID " + e.getKey() + ": " + e.getValue() + " orders"));
            }
        }
    }

    // --- 8. FINANCIAL SUBMENU ---
    private void financialSubMenu() {
        while (true) {
            System.out.println("\n--- REVENUE & PAYMENTS ---");
            System.out.println("1. View Total Platform Revenue\n" +
                    "2. View Total Agent Payouts\n" +
                    "3. Check Customer Total Spending\n" +
                    "0. BACK");

            int choice = ValidationUtil.getValidInt(sc , "choice" , 0);
            if (choice == 0) break;
            switch (choice) {
                case 1 -> System.out.println("Total Platform Revenue: " + facade.getAdminService().getTotalPlatformRevenue());
                case 2 -> System.out.println("Total Agent Payouts: " + facade.getAdminService().getTotalAgentPayouts());
                case 3 -> {
                    System.out.print("Customer ID: ");
                    String cid = String.valueOf(ValidationUtil.getValidInt( sc , " Customer ID " , 1));
                    System.out.println("Total Spent: " + facade.getAdminService().getCustomerTotalSpent(cid));
                }
            }
        }
    }
}