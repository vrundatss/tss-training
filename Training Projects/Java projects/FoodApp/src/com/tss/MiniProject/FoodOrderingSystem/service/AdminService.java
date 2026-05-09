package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.data.DataStore;
import com.tss.MiniProject.FoodOrderingSystem.exceptions.DuplicateCategoryException;
import com.tss.MiniProject.FoodOrderingSystem.model.Admin.Admin;
import com.tss.MiniProject.FoodOrderingSystem.model.Constants.Constant;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
import com.tss.MiniProject.FoodOrderingSystem.model.Order.Order;
import com.tss.MiniProject.FoodOrderingSystem.model.enums.DynamicCategoryRegistry;
import com.tss.MiniProject.FoodOrderingSystem.model.enums.ItemCategoryType;
import com.tss.MiniProject.FoodOrderingSystem.model.Order.OrderStatus;


import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class AdminService {

    private final DataStore db = DataStore.getInstance();
    private final Scanner sc = new Scanner(System.in);

    private Admin admin;

    // ---------------- ADMIN ----------------

    public Admin getAdmin() {
        return admin;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    public void addAdmin(Admin admin) {

        if (admin == null) {
            throw new IllegalArgumentException("Admin cannot be null!");
        }

        boolean exists = db.getAdmins().values().stream()
                .anyMatch(a ->
                        a.getUsername().equalsIgnoreCase(admin.getUsername())
                                || (a.getEmail() != null &&
                                a.getEmail().equalsIgnoreCase(admin.getEmail()))
                );

        if (exists) {
            throw new IllegalArgumentException(
                    "Admin with username or email already exists!");
        }

        db.getAdmins().put(admin.getId(), admin);

        System.out.println("Admin " + admin.getName() +
                " (" + admin.getUsername() + ") successfully added!");
    }

    // ---------------- DELIVERY AGENT ----------------

    public DeliveryAgent getDeliveryAgentById(String agentId) {

        return db.getAgents().get(agentId);
    }

    public List<DeliveryAgent> listAllAgents() {

        return db.getAgents().values()
                .stream()
                .collect(Collectors.toList());
    }

    public void updateAgentStatus(String agentId, boolean isFree) {

        DeliveryAgent agent = db.getAgents().get(agentId);

        if (agent != null) {
            agent.setAvailable(isFree);
        }
    }

    // ---------------- CUSTOMER MANAGEMENT ----------------

    public List<Customer> listCustomers() {

        return db.getCustomers().values()
                .stream()
                .collect(Collectors.toList());
    }

    public void removeCustomer(String id) {

        db.getCustomers().remove(id);
    }

    // ---------------- CATEGORY MANAGEMENT ----------------

    public void listCategories() {

        System.out.printf("| %-15s |%n",
                "Category");

        System.out.println("-------------------------");

        // Enum categories
        for (ItemCategoryType cat : ItemCategoryType.values()) {

            System.out.printf("| %-15s |%n",
                    cat.name());
        }

        // Dynamic categories
        for (DynamicCategoryRegistry.DynamicCategory cat : DynamicCategoryRegistry.getAllDynamicCategories()) {
            System.out.printf("| %-15s |%n",
                    cat.getName());
        }
    }

    public void addCategory(String categoryName)
            throws DuplicateCategoryException {

        String cat = categoryName.toUpperCase();

        boolean existsInEnum = Arrays.stream(ItemCategoryType.values())
                .anyMatch(e -> e.name().equalsIgnoreCase(cat));

        boolean existsInDynamic =
                DynamicCategoryRegistry.exists(cat);

        if (existsInEnum || existsInDynamic) {

            throw new DuplicateCategoryException(
                    "Category '" + cat + "' already exists!");
        }

//        System.out.print("Enter Tax Rate (e.g. 0.05 for 5%): ");
//        double tax = sc.nextDouble();
//
//        System.out.print("Enter Discount Rate (e.g. 0.10 for 10%): ");
//        double discount = sc.nextDouble();

        DynamicCategoryRegistry.addCategory(cat);

        System.out.println(
                "Category '" + cat + "' successfully added!");
    }

    // ---------------- ORDER MANAGEMENT ----------------

    public List<Order> getUserOrderHistory(String customerId) {

        return db.getOrders().values().stream()
                .filter(o -> o.getCustomerId().equals(customerId))
                .collect(Collectors.toList());
    }

    // ---------------- REVENUE MANAGEMENT ----------------

    public double getTotalPlatformRevenue() {

        return db.getOrders().values().stream()
                .mapToDouble(Order::getFinalAmount)
                .sum();
    }


    public double getTotalAgentPayouts() {

        return db.getOrders().values().stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .mapToDouble(o -> Constant.AGENT_FLAT_PAYOUT)
                .sum();
    }

    public double getCustomerTotalSpent(String customerId) {

        return db.getOrders().values().stream()
                .filter(o -> o.getCustomerId().equals(customerId))
                .mapToDouble(Order::getFinalAmount)
                .sum();
    }
}