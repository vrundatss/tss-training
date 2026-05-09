package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.data.DataStore;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.Order.OrderStatus;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
//import com.tss.MiniProject.FoodOrderingSystem.model.menu.MenuItem;
import com.tss.MiniProject.FoodOrderingSystem.model.Order.Order;
//import com.tss.MiniProject.FoodOrderingSystem.model.Order.PendingStatus;
import com.tss.MiniProject.FoodOrderingSystem.model.enums.ItemCategoryType;
import com.tss.MiniProject.FoodOrderingSystem.repository.DiscountRepository;
import com.tss.MiniProject.FoodOrderingSystem.util.ValidationUtil;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.*;
import java.util.Scanner;

import static com.tss.MiniProject.FoodOrderingSystem.util.ColorUtils.RESET;
import static com.tss.MiniProject.FoodOrderingSystem.util.ColorUtils.YELLOW;

public class CustomerService {
    private final DataStore db = DataStore.getInstance();
    private DiscountRepository discountRepo;

    Scanner sc = new Scanner(System.in);

    public CustomerService() {}

    public CustomerService(DiscountRepository discountRepository) {
        this.discountRepo = discountRepository;
    }


    public void registerCustomer(Customer customer) {
//        db.getCustomers().add(customer);
        db.getCustomers().put(customer.getId(), customer);
    }

    public Customer getCustomerById(String customerId) {
        return db.getCustomers().values().stream()
                .filter(c -> c.getId().equalsIgnoreCase(customerId))
                .findFirst()
                .orElse(null);
    }

    public void viewByCategory() {

        System.out.println("\n\u001B[35m--- SELECT CATEGORY ---\u001B[0m");

        ItemCategoryType[] categories = ItemCategoryType.values();

        for (int i = 0; i < categories.length; i++) {
            System.out.printf("%d. %-15s%n", (i + 1), categories[i].name());
        }

        System.out.println("0. BACK");
        System.out.print("Select Category Number: ");

        int catChoice = ValidationUtil.getValidInt(sc, "Category Number", 0);

        if (catChoice > 0 && catChoice <= categories.length) {

            ItemCategoryType selectedCategory = categories[catChoice - 1];

            List<FoodItem> items = db.getFoodItems()
                    .stream()
                    .filter(item -> item.getCategory() == selectedCategory)
                    .toList();

            if (items.isEmpty()) {
                System.out.println(YELLOW + "No items available in "
                        + selectedCategory.name() + "." + RESET);
                return;
            }

            displayHeader(selectedCategory.name());

            for (FoodItem item : items) {
//
//                double finalPrice =
//                        selectedCategory.calculateFinalPrice(item.getPrice());

                System.out.printf("| %-10s | %-25s | ₹%-9.2f |%n",
                        item.getName(),
                        item.getName(),
                        item.getPrice());
            }

            System.out.println("=".repeat(80));
        }
    }

    private void displayHeader(String catName) {
        System.out.println("\n" + "\u001B[1;37m" + "Items in " + catName.toUpperCase() + "\u001B[0m");
        System.out.println("=".repeat(80));
        System.out.printf("| %-10s | %-25s | %-10s |%n",
                "ID", "NAME", "BASE");
        System.out.println("=".repeat(80));
    }

    // ===> ORDERING FLOW

    public Order checkout(String customerId,
                          Map<String, Integer> cart,
                          double total,
                          double discount,
                          double finalAmount,
                          String discountStrategyName) {

        String orderId = String.valueOf(db.getOrders().size() + 1);

        Order order = new Order.Builder()
                .orderId(orderId)
                .customerId(customerId)
                .items(new HashMap<>(cart))
                .totalAmount(total)
                .discount(discount)
                .finalAmount(finalAmount)
                .status(OrderStatus.PENDING)
                .appliedDiscountStrategy(discountStrategyName)
                .build();

        db.getOrders().put(orderId, order);

        return order;
    }

}