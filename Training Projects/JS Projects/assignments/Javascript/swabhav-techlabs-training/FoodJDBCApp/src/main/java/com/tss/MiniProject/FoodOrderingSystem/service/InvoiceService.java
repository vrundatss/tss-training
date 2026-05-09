package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
import com.tss.MiniProject.FoodOrderingSystem.model.order.Order;
import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderItem;
import com.tss.MiniProject.FoodOrderingSystem.model.Payment.Payment;
import com.tss.MiniProject.FoodOrderingSystem.repository.FoodItemRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.OrderItemRepository;

import java.time.format.DateTimeFormatter;
import java.util.List;

import static com.tss.MiniProject.FoodOrderingSystem.util.ColorUtils.*;

public class InvoiceService {

    private OrderItemRepository orderItemRepo;
    private FoodItemRepository foodItemRepo;

    public InvoiceService(OrderItemRepository orderItemRepo,
                          FoodItemRepository foodItemRepo) {
        this.orderItemRepo = orderItemRepo;
        this.foodItemRepo = foodItemRepo;
    }

    public void printInvoice(Order order, Payment payment,
                             DeliveryAgent agent,
                             String discountName,
                             double discountAmount) {

        List<OrderItem> items = orderItemRepo.findByOrderId(order.getOrderId());

        String border = "═".repeat(70);
        String divider = "─".repeat(70);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm");

        System.out.println("\n" + CYAN + "╔" + border + "╗" + RESET);
        System.out.println(CYAN + "║" + WHITE_BOLD +
                String.format(" %-68s ", "OFFICIAL TAX INVOICE") + CYAN + "║" + RESET);
        System.out.println(CYAN + "╠" + border + "╣" + RESET);

        // ORDER INFO
        System.out.printf(CYAN + "║" + RESET + " %-15s : %-51s " + CYAN + "║%n",
                "Order ID", "#" + order.getOrderId());

        System.out.printf(CYAN + "║" + RESET + " %-15s : %-51s " + CYAN + "║%n",
                "Customer ID", order.getCustomerId());

        System.out.printf(CYAN + "║" + RESET + " %-15s : %-51s " + CYAN + "║%n",
                "Date", order.getCreatedAt().format(dtf));

        System.out.println(CYAN + "╟" + divider + "╢" + RESET);

        // ITEMS HEADER
        System.out.printf(CYAN + "║" + WHITE_BOLD +
                        " %-25s %-8s %-10s %-12s " + CYAN + "║%n",
                "ITEM NAME", "QTY", "PRICE", "SUBTOTAL");

        System.out.println(CYAN + "╟" + divider + "╢" + RESET);

        double subtotal = 0;

        for (OrderItem item : items) {

            double price = item.getPrice();
            double itemTotal = price * item.getQuantity();
            subtotal += itemTotal;

            String itemName = item.getFoodName();
            try {
                itemName = foodItemRepo.findById(item.getFoodItemId()).getName();
            } catch (Exception e) {}

            System.out.printf(CYAN + "║" + RESET +
                            " %-25s x%-7d ₹%-9.2f ₹%-11.2f " + CYAN + "║%n",
                    itemName,
                    item.getQuantity(),
                    price,
                    itemTotal);
        }

        System.out.println(CYAN + "╟" + divider + "╢" + RESET);

        // SUBTOTAL
        System.out.printf(CYAN + "║" + RESET +
                        " %-50s ₹%-12.2f " + CYAN + "║%n",
                "Subtotal", subtotal);

        // DISCOUNT
        if (discountAmount > 0) {
            System.out.printf(CYAN + "║" + GREEN +
                            " %-50s -₹%-11.2f " + CYAN + "║%n",
                    discountName, discountAmount);
        }

        // FINAL TOTAL
        System.out.printf(CYAN + "║" + GREEN +
                        " %-50s ₹%-12.2f " + CYAN + "║%n",
                "TOTAL PAYABLE", order.getFinalAmount());

        System.out.println(CYAN + "╠" + border + "╣" + RESET);

        // PAYMENT
        System.out.println(CYAN + "║" + WHITE_BOLD + " PAYMENT: " + RESET +
                String.format("%-12s | STATUS: %-30s",
                        payment.getMethod(), payment.getStatus()) +
                CYAN + " ║" + RESET);

        // DELIVERY
        String agentName = (agent != null)
                ? agent.getUsername()
                : "Pending Assignment";

        System.out.println(CYAN + "║" + WHITE_BOLD + " DELIVERY: " + RESET +
                String.format("%-55s", agentName) +
                CYAN + " ║" + RESET);

        System.out.println(CYAN + "╚" + border + "╝" + RESET);
        System.out.println(GREEN + "        Thank you for ordering!" + RESET + "\n");
    }
}