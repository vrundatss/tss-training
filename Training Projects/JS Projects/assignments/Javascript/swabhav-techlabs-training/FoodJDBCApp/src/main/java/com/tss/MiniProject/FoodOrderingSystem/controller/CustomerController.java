package com.tss.MiniProject.FoodOrderingSystem.controller;

import com.tss.MiniProject.FoodOrderingSystem.exceptions.EmailAlreadyExistsException;
import com.tss.MiniProject.FoodOrderingSystem.exceptions.PhoneNumberAlreadyExistsException;
import com.tss.MiniProject.FoodOrderingSystem.exceptions.ResourceNotFoundException;
import com.tss.MiniProject.FoodOrderingSystem.model.Address.Address;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
import com.tss.MiniProject.FoodOrderingSystem.model.User.UserRole;
import com.tss.MiniProject.FoodOrderingSystem.model.cart.CartItem;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import com.tss.MiniProject.FoodOrderingSystem.model.order.Order;
import com.tss.MiniProject.FoodOrderingSystem.model.Payment.Payment;
import com.tss.MiniProject.FoodOrderingSystem.model.discount.DiscountStrategy;
import com.tss.MiniProject.FoodOrderingSystem.model.Category.ItemCategoryType;
import com.tss.MiniProject.FoodOrderingSystem.repository.DiscountRepository;
import com.tss.MiniProject.FoodOrderingSystem.service.OrderService;
import com.tss.MiniProject.FoodOrderingSystem.util.PasswordUtil;
import com.tss.MiniProject.FoodOrderingSystem.util.ValidationUtil;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;


public class CustomerController {
    private final AppFacade facade;
    private final Scanner sc;

    private Customer currentCustomer;

    public CustomerController(AppFacade facade, Scanner sc) {
        this.facade = facade;
        this.sc = sc;
    }

    public void setCurrentCustomer(Customer currentCustomer) {
        this.currentCustomer = currentCustomer;
    }

    public void authMenu() {
//        sc.nextLine();
        while (true) {
            System.out.println("\n===== CUSTOMER PANEL =====");
            System.out.println("1. Login");
            System.out.println("2. Sign Up (For New Customer)");
            System.out.println("3. Logout");
            System.out.print("Selection: ");

            int choice = ValidationUtil.getValidInt(sc , "choice" , 1);
            if (choice == 3) break;

            switch (choice) {
                case 1 -> {
                    try {
                        handleLogin();

                        if (currentCustomer != null) {
                            showMainMenu();
                            currentCustomer = null; // to reset the logout
                        } else {
                            System.out.println("Error: Invalid username or password");
                        }

                    } catch (Exception e) {
                        System.out.println("Login exception : " + e.getMessage());
                        sc.nextLine();
                        continue;
                    }
                }
                case 2 -> handleSignup();
                default -> System.out.println("Invalid selection.");
            }


        }
    }

    private void handleLogin() {
        sc.nextLine();
        System.out.println("\n--- Customer Login ---");
        System.out.print("Enter Username: ");
        String user = ValidationUtil.getValidUsername(sc);

        System.out.print("Enter Password: ");
        String pass = ValidationUtil.getValidPassword(sc);

        String hashedPassword = PasswordUtil.hash(pass);

        Customer customer = (Customer) facade.getAuthService().login(UserRole.CUSTOMER ,user, hashedPassword);

        if (customer != null) {
            this.currentCustomer = customer;
            System.out.println("Login Successful! Welcome, " + customer.getName());

            facade.getNotificationService().subscribeCustomer(currentCustomer);
        } else {
            System.out.println("Invalid Username or Password...");
        }
    }

    private void handleSignup() {
        sc.nextLine();
        System.out.println("\n--- Create Customer Account ---");
        System.out.print("Name: ");
        String name = ValidationUtil.getValidName(sc);
        System.out.print("Username: ");
        String user = ValidationUtil.getValidUsername(sc);
        System.out.print("Password: ");
        String pass = ValidationUtil.getValidPassword(sc);
        System.out.print("Email: ");
        String email = ValidationUtil.getValidEmail(sc);
        System.out.print("Phone Number: ");
        String phone = ValidationUtil.getValidPhone(sc);

        String hashedPassword = PasswordUtil.hash(pass);

        try {

            Customer c = facade.getAuthService().registerCustomer(name, user, email, hashedPassword , phone);
            System.out.println("Registration Successful! Your ID: " + c.getId());

        }catch (EmailAlreadyExistsException | PhoneNumberAlreadyExistsException e){
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
        }
    }

    private void showMainMenu() {
        while (true) {
            System.out.println("\n--- CUSTOMER MAIN MENU ---");
            System.out.println("1. Browse Menu & Add to Cart");
            System.out.println("2. View Cart & Checkout");
            System.out.println("3. View Order History & Track");
            System.out.println("4. Set Current Address");
            System.out.println("5. View Notifications");
            System.out.println("0. BACK");

            System.out.print("Selection: ");

            int choice = ValidationUtil.getValidInt(sc , "choice"  , 0);
            if (choice == 0) break;

            switch (choice) {
                case 1 -> browsingSubMenu();
                case 2 -> cartSubMenu();
                case 3 -> historySubMenu();
                case 4 -> setCurrentAddress();
                case 5 -> notificationMenu();
                default -> System.out.println("Invalid selection.");
            }
        }
    }

    private void setCurrentAddress() {
        System.out.println("\n--- ADD NEW ADDRESS ---");

        try {
            sc.nextLine();
            System.out.print("Enter Flat/House Number: ");
            String flat = sc.nextLine().trim();

            System.out.print("Enter Area/Locality: ");
            String area = sc.nextLine().trim();

            System.out.print("Enter City: ");
            String city = sc.nextLine().trim();

            System.out.print("Enter Pincode: ");
            String pincode = sc.nextLine().trim();

            // Optional: basic validation
            if (flat.isEmpty() || area.isEmpty() || city.isEmpty() || pincode.isEmpty()) {
                System.out.println("Error: All fields are required.");
                return;
            }

            if (!pincode.matches("\\d{5,6}")) {
                System.out.println("Error: Pincode must be 5 or 6 digits.");
                return;
            }

            Address address = new Address();
            address.setFlatNumber(flat);
            address.setArea(area);
            address.setCity(city);
            address.setPincode(pincode);

            facade.getAddressService().addAddress(Integer.parseInt(currentCustomer.getId()), address);

            System.out.println("Address added successfully.");

        } catch (Exception e) {
            System.out.println("Failed to add address: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // --- SUBMENU 1: BROWSING ---
    private void browsingSubMenu() {
        while (true) {
            System.out.println("\n--- BROWSE MENU ---");
            System.out.println("1. View All Items");
//            System.out.println("2. View by Category");
            System.out.println("2. Add Item to Cart");
            System.out.println("0. BACK");
            int choice = ValidationUtil.getValidInt(sc , "choice"  , 0);
            if (choice == 0) break;

            switch (choice) {
                case 1 -> viewMenuForCustomer();
//                case 2 -> facade.getCustomerService().viewByCategory();
                case 2 -> handleAddToCart();
            }
        }
    }

    public void viewMenuForCustomer() {

        List<FoodItem> menu = facade.getMenuService().listAllMenuItems();

        //   group by category
        Map<ItemCategoryType, List<FoodItem>> groupedMenu = menu.stream()
                .filter(FoodItem::isAvailable)
                .filter(item -> item.getCategory() != null)
                .collect(Collectors.groupingBy(FoodItem::getCategory));

        // if menu is empty
        if (groupedMenu.isEmpty()) {
            System.out.println("\u001B[33m" + "Sorry! The menu is currently unavailable." + "\u001B[0m");
            return;
        }

        System.out.println("\n" + "═".repeat(75));
        System.out.printf("\u001B[1;37m %-50s %n\u001B[0m", "FOOD MENU");
        System.out.println("═".repeat(75));

        groupedMenu.forEach((category, items) -> {
            System.out.println("\n" + "\u001B[35m" + category.name() + "\u001B[0m");
            System.out.println("─".repeat(70));
            System.out.printf("| %-12s | %-40s | %-10s |%n", "ID", "NAME", "PRICE");

            for (FoodItem item : items) {
                System.out.printf("| %-12s | %-40s | ₹%-8.2f |%n",
                        item.getId(),
                        item.getName(),
                        item.getPrice());
            }
        });

        System.out.println("═".repeat(75));
    }

    // --- SUBMENU 2: CART & CHECKOUT ---
    public void cartSubMenu() {

        while (true) {

            List<CartItem> cartItems = facade.getCartService()
                    .viewCart(currentCustomer.getId());

            if (cartItems.isEmpty()) {
                System.out.println("\n--- YOUR CART ---");
                System.out.println("\u001B[33mYour cart is empty.\u001B[0m");
                break;
            }

            // -------- DISPLAY CART --------
            System.out.println("\n" + "=".repeat(60));
            System.out.printf("\u001B[36m| %-10s | %-25s | %-5s | %-10s |%n\u001B[0m",
                    "ID", "ITEM", "QTY", "SUBTOTAL");
            System.out.println("-".repeat(60));

            double total = 0;

            for (CartItem item : cartItems) {

                double sub = item.getSubTotal();
                total += sub;

                System.out.printf("| %-10d | %-25s | %-5d | ₹%-9.2f |%n",
                        item.getFoodItemId(),
                        item.getFoodName(),
                        item.getQuantity(),
                        sub);
            }

            System.out.println("=".repeat(60));
            System.out.printf("\u001B[1m%-45s ₹%-10.2f%n\u001B[0m", "GROSS TOTAL:", total);

            // -------- MENU --------
            System.out.println("\n1. Apply Discount & Checkout");
            System.out.println("2. Checkout without Discount");
            System.out.println("3. Remove Item");
            System.out.println("4. Clear Cart");
            System.out.println("0. BACK");

            int choice = ValidationUtil.getValidInt(sc, "Choice", 0);
            if (choice == 0) break;

            if (choice == 3) {
                System.out.print("Enter Item ID: ");
                int itemId = sc.nextInt();

                facade.getCartService().removeItem(currentCustomer.getId(), itemId);
                continue;
            }

            if (choice == 4) {
                facade.getCartService().clearCart(currentCustomer.getId());
                break;
            }

            // -------- DISCOUNT --------
            double discountAmount = 0;
            String discountName = "No Discount";

            if (choice == 1) {
                DiscountStrategy strategy = selectActiveDiscountStrategy(total);

                if (strategy != null) {
                    discountAmount = strategy.applyDiscount(total);
                    discountName = strategy.getDescription();

                    System.out.printf("\n\u001B[32m%s Applied! Saved ₹%.2f\u001B[0m%n",
                            discountName, discountAmount);
                }
            }

            double finalPayable = total - discountAmount;

            try {
                // -------- ADDRESS --------

                int addressId = -1;

                while (true) {

                    System.out.println("\nDelivery Address options :");
                    System.out.println("1. Use Saved Address");
                    System.out.println("2. Add New Address");
                    System.out.print("Choice: ");

                    int addrChoice = ValidationUtil.getValidInt(sc, "choice", 1);

                    if (addrChoice == 1) {

                        List<Address> addresses =
                                facade.getAddressService().getCustomerAddresses(currentCustomer.getId());

                        if (addresses.isEmpty()) {
                            System.out.println("No saved addresses found. Please add a new one.");
                            setCurrentAddress();
                            continue;
                        }

                        System.out.println("\nSelect Delivery Address:");
                        for (Address addr : addresses) {
                            System.out.println(addr.getAddress_id() + " ==> " + addr);
                        }

                        System.out.print("Enter Address ID: ");
                        addressId = sc.nextInt();

                        break;

                    } else if (addrChoice == 2) {

                        setCurrentAddress();

                        System.out.println("Now select the newly added address...");
                        continue;

                    } else {
                        System.out.println("Invalid choice. Try again.");
                    }
                }

                // -------- CREATE ORDER --------
                Order order = facade.getCustomerService()
                        .checkout(currentCustomer.getId(), addressId, finalPayable );

                System.out.println("Order placed! ID: " + order.getOrderId());

                // -------- PAYMENT --------
                boolean paymentSuccess =
                        facade.getPaymentService().handlePayment(sc, order);

                if (paymentSuccess) {
                    System.out.println("\n\u001B[32mPayment successful!\u001B[0m");

                    // fetch payment
                    Payment payment = facade.getPaymentService()
                            .findPaymentByOrderId(order.getOrderId());

                    if (payment == null) {
                        throw new RuntimeException("Payment not found for order: " + order.getOrderId());
                    }

                    // fetch agent
                    DeliveryAgent agent = null;

                    if (order.getDeliveryAgentId() != null) {
                        agent = facade.getAdminService()
                                .getDeliveryAgentById(order.getDeliveryAgentId());
                    }

                    if (facade.getInvoiceService() != null) {
                        facade.getInvoiceService()
                                .printInvoice(order, payment, agent , discountName , discountAmount);
                    }

                    if (facade.getNotificationService() != null) {
                        facade.getNotificationService()
                                .notifyUser(currentCustomer,
                                        "Order #" + order.getOrderId() + " placed successfully.");
                    }

                    break;
                }else {

                    facade.getOrderService().removeOrder(order.getOrderId());

                    System.out.println("\u001B[33mPayment failed...\u001B[0m");
                }

            } catch (Exception e) {
                System.out.println("\u001B[31mCheckout Failed: " + e.getMessage() + "\u001B[0m");
            }
        }
    }

    private DiscountStrategy selectActiveDiscountStrategy(double total) {

        if (facade.getDiscountService() == null) return null;

        List<DiscountStrategy> activeDiscounts =
                facade.getDiscountService().getApplicableDiscounts(total);

        if (activeDiscounts.isEmpty()) {
            System.out.println("No discounts available.");
            return null;
        }

        System.out.println("\n--- AVAILABLE DISCOUNTS ---");

        for (int i = 0; i < activeDiscounts.size(); i++) {
            System.out.println((i + 1) + ". " + activeDiscounts.get(i).getDescription());
        }

        System.out.println("0. BACK");
        System.out.print("Choice: ");

        int choice = ValidationUtil.getValidInt(sc, "choice", 0);

        if (choice == 0 || choice > activeDiscounts.size()) return null;

        return activeDiscounts.get(choice - 1);
    }

    private void handleAddToCart() {
        viewMenuForCustomer();
        System.out.print("Enter Item ID: ");
        int itemId = ValidationUtil.getValidInt(sc , " Item ID " , 0);

        FoodItem item = facade.getMenuService().getItemById(itemId);

        if (item == null) {
            System.out.println("Item not found.");
            return;
        }

        if (item != null) {
            sc.nextLine();
            System.out.print("Enter Quantity: ");
            int qty = ValidationUtil.getValidQty(sc, "Quantity", 0, 100);

            facade.getCartService().addItem(currentCustomer.getId(),itemId, qty);
            System.out.println("Item Successfully added to cart.");

        } else {
            System.out.println("Item not found.");
        }
    }

    private void notificationMenu() {
        System.out.println("\n--- INBOX ---");
        var inbox = currentCustomer.getNotifications();

        if (inbox.isEmpty()) {
            System.out.println("No new notifications.");
        } else {
            inbox.forEach(System.out::println);
            System.out.print("\nClear all notifications? (y/n): ");
            if(ValidationUtil.getValidBoolean(sc))
                inbox.clear();
        }
    }

    // --- SUBMENU 3: HISTORY & TRACKING ---
    private void historySubMenu() {
        while (true) {
            List<Order> orders = facade.getOrderService().getUserOrderHistory(currentCustomer.getId());

            System.out.println("\n--- MY ORDERS ---");
            if (orders.isEmpty()) {
                System.out.println("No orders found.");
                break;
            }

            System.out.printf("%-5s | %-30s | %-12s | %-10s | %-10s%n", "ID", "ITEMS", "STATUS", "TOTAL", "DATE");
            System.out.println("-".repeat(85));

            for (Order o : orders) {

                // to convert ID map into a String of Names
                Map<Integer, Integer> itemMap =
                        facade.getOrderService().getItemIdQty(o.getOrderId());

                String itemNames = itemMap.keySet().stream()
                        .map(id -> {
                            FoodItem item = facade.getMenuService().getItemById(id);
                            return (item != null) ? item.getName() : "Unknown Item";
                        })
                        .collect(Collectors.joining(", "));

                System.out.printf("#%-4d | %-30s | %-12s | ₹%-9.2f | %-10s%n",
                        o.getOrderId(),
                        itemNames,
                        o.getStatus().name(),
                        o.getFinalAmount(),
                        o.getCreatedAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            }

            System.out.println("\n1. View Full Details / Order Tracking");
            System.out.println("2. Cancel Order (Only if Placed and Not Assigned)");
            System.out.println("0. BACK");
            System.out.print("Selection: ");
            int choice = ValidationUtil.getValidInt(sc, "Selection", 0);

            if (choice == 0) break;
            if (choice == 1) facade.getOrderService().handleTrackOrder(sc , currentCustomer);
            if (choice == 2) facade.getOrderService().handleCancelOrder(sc , currentCustomer);
        }
    }

}