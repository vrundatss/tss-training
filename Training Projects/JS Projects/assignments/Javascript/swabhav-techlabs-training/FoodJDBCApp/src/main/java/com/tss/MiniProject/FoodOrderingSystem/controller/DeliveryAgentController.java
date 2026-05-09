package com.tss.MiniProject.FoodOrderingSystem.controller;

import com.tss.MiniProject.FoodOrderingSystem.model.Address.Address;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
import com.tss.MiniProject.FoodOrderingSystem.model.User.UserRole;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import com.tss.MiniProject.FoodOrderingSystem.model.order.Order;
import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderStatus;
import com.tss.MiniProject.FoodOrderingSystem.util.ValidationUtil;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class DeliveryAgentController {
    private final AppFacade facade;
    private final Scanner sc;
    private DeliveryAgent currentAgent = null;

    public DeliveryAgentController(AppFacade facade, Scanner sc) {
        this.facade = facade;
        this.sc = sc;
    }

    public void authMenu() {
        sc.nextLine();
        while (true) {
            System.out.println("\n--- DELIVERY AGENT ACCESS ---");
            System.out.println("1. Agent Login");
            System.out.println("2. Agent Registration");
            System.out.println("3. Logout");
            System.out.println("0. BACK");
            System.out.print("Selection: ");

            int choice = ValidationUtil.getValidInt(sc , "choice" , 0);
            if (choice == 0 || choice == 3) break;

            switch (choice) {
                case 1 ->{
                    try{
                        handleLogin();
                        if (currentAgent != null) {
                            showMainMenu();
                            currentAgent = null; // it will reset the session on logout
                        }

                    }catch (Exception e){
                        System.out.println("Login exception : " + e.getMessage());
                        sc.nextLine();
                    }
                }
                case 2 -> handleSignup();
                default -> System.out.println("Invalid selection.");
            }
        }
    }


    private void handleLogin() {

        System.out.print("Enter Username : ");
        String email =ValidationUtil.getValidUsername(sc);

        System.out.print("Enter Password : ");
        String password = ValidationUtil.getValidPassword(sc);

        DeliveryAgent agent = (DeliveryAgent) facade.getAuthService().login(UserRole.DELIVERY_AGENT , email, password);

        if (agent != null) {
            currentAgent = agent;
            System.out.println("Login Successful! Welcome, " + agent.getName());

            // to enable notifications
            facade.getNotificationService().subscribeAgent(currentAgent);

            showMainMenu();
        } else {
            System.out.println("Invalid Email or Password.");
        }
    }

    private void handleSignup() {
        System.out.print("Name: ");
        String name = ValidationUtil.getValidName(sc);

        System.out.print("Username: ");
        String username = ValidationUtil.getValidUsername(sc);

        System.out.print("Email: ");
        String email = ValidationUtil.getValidEmail(sc);

        System.out.print("Phone: ");
        String phone = ValidationUtil.getValidPhone(sc);

        System.out.print("Vehicle Number: ");
        String vehicle = ValidationUtil.getValidVehicleNumber(sc);

        System.out.print("Password: ");
        String password = ValidationUtil.getValidPassword(sc);

        try {
            facade.getAuthService()
                    .registerDeliveryAgent(name,username,password,email,phone,vehicle);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void showMainMenu() {
        while (true) {
            System.out.println("\n--- AGENT DASHBOARD ---");
            System.out.println("Status: " + (currentAgent.isAvailable() ? "Online/Free" : "Busy/On-Delivery"));
            System.out.println("1. Tasks: Assigned Orders");
            System.out.println("2. Wallet: Earnings");
            System.out.println("3. Profile: Availability Toggle");
            System.out.println("4. View Notifications");
            System.out.println("0. BACK");
            System.out.print("Selection: ");

            int choice = ValidationUtil.getValidInt(sc , "choice" , 0);
            if (choice == 0) break;

            switch (choice) {
                case 1 -> tasksSubMenu();
                case 2 -> walletSubMenu();
                case 3 -> toggleAvailability();
                case 4->  notificationMenu();
                default -> System.out.println("Invalid selection.");
            }
        }
    }

    // TASKS and ORDER MANAGEMENT
    private void tasksSubMenu() {

        System.out.println("\n" + "═".repeat(90));
        System.out.println("          DELIVERY DASHBOARD");
        System.out.println("═".repeat(90));

        List<Order> assigned =
                facade.getDeliveryService().getAssignedOrders(currentAgent.getId(), OrderStatus.ASSIGNED);

        System.out.println("\nREADY FOR PICKUP");
        System.out.println("=".repeat(90));

        if (assigned.isEmpty()) {
            System.out.println("No orders to pick.");
        } else {
            assigned.forEach(this::printOrderDetails);
        }

        List<Order> outForDelivery =
                facade.getDeliveryService().getOutForDeliveryOrders(currentAgent.getId(), OrderStatus.OUT_FOR_DELIVERY);

        System.out.println("\nOUT FOR DELIVERY");
        System.out.println("=".repeat(90));

        if (outForDelivery.isEmpty()) {
            System.out.println("No active deliveries.");
        } else {
            outForDelivery.forEach(this::printOrderDetails);
        }

        // ACTIONS
        while (true) {
            System.out.println("\n1. Accept Order");
            System.out.println("2. Mark Delivered");
            System.out.println("0. BACK");

            int choice = ValidationUtil.getValidInt(sc, "choice", 0);
            if (choice == 0) break;

            System.out.print("Enter Order ID: ");
            int oid = ValidationUtil.getValidInt(sc, "Order ID", 0);

            try {
                switch (choice) {
                    case 1 -> facade.getDeliveryService().acceptOrder(currentAgent.getId(), oid);
                    case 2 -> facade.getDeliveryService().markDelivered(currentAgent.getId(), oid);
                    default -> System.out.println("Invalid option");
                }
            } catch (Exception e) {
                System.out.println("Action Failed: " + e.getMessage());
            }
        }
    }

    private void printOrderDetails(Order o) {

        Customer customer = facade.getCustomerService().getCustomerById(o.getCustomerId());

        String custName = (customer != null) ? customer.getUsername() : "Unknown";
        String custPhone = (customer != null) ? customer.getPhoneNumber() : "N/A";

        Address addr = facade.getAddressService().getAddressById(o.getDeliveryAddressId());

        String custAddress = (addr != null)
                ? addr.getFlatNumber() + ", " + addr.getArea() + ", " + addr.getCity() + " - " + addr.getPincode()
                : "Address not available";

        Map<Integer, Integer> itemMap =
                facade.getOrderService().getItemIdQty(o.getOrderId());

        String itemNames = itemMap.entrySet().stream()
                .map(e -> {
                    FoodItem item = facade.getMenuService().getItemById(e.getKey());
                    String name = (item != null) ? item.getName() : "Unknown";
                    return name + " x " + e.getValue();
                })
                .collect(Collectors.joining(", "));

//        String payMethod = (o.getPaymentMethod() != null) ? String.valueOf(o.getPaymentMethod()) : "Not Set";

        System.out.println("┌" + "─".repeat(88));
        System.out.println("│ ORDER #" + o.getOrderId() + "   [" + o.getStatus() + "]");
        System.out.println("├" + "─".repeat(88));
        System.out.println("│ Customer : " + custName);
        System.out.println("│ Phone    : " +  custPhone );
        System.out.println("│ Address  : " + custAddress);
        System.out.println("│ Items    : " + itemNames);
        System.out.println("│ Amount   : ₹" + o.getFinalAmount());
        System.out.println("└" + "─".repeat(88));
    }

    // --- SUBMENU 2: EARNINGS & HISTORY ---
    private void walletSubMenu() {
//        while (true) {
            System.out.println("\n--- MY WALLET ---");
            System.out.println("Total Earnings : ₹" + currentAgent.getEarnings());

//            System.out.println("\n1. View Delivered Order History");
            System.out.println("0. BACK");
            int choice = ValidationUtil.getValidInt(sc , "choice" , 0);
            if (choice == 0) return;
//
//            if (choice == 1) {
//                System.out.println("\n--- Delivered History ---");
//                facade.getDeliveryService().getDeliveredHistory(currentAgent.getId())
//                        .forEach(o -> System.out.println("Order #" + o.getOrderId()+ " | Flat Payout: " + currentAgent.getEarnings()));
//            }
//        }
    }

    private void toggleAvailability() {
        boolean currentStatus = currentAgent.isAvailable();
        facade.getDeliveryService().updateAgentStatus(currentAgent.getId(), !currentStatus);
        System.out.println("Status toggled to: " + (!currentStatus ? "Online" : "Offline"));
    }

    private void notificationMenu() {
        System.out.println("\n--- INBOX ---");
        var inbox = currentAgent.getNotifications();

        if (inbox.isEmpty()) {
            System.out.println("No new notifications.");
        } else {
            inbox.forEach(System.out::println);
            System.out.print("\nClear all notifications? (y/n): ");
            if (sc.next().equalsIgnoreCase("y")) inbox.clear();
        }
    }
}