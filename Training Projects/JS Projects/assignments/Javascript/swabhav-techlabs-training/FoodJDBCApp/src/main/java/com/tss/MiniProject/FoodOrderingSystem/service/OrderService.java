package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
import com.tss.MiniProject.FoodOrderingSystem.model.cart.Cart;
import com.tss.MiniProject.FoodOrderingSystem.model.cart.CartItem;
import com.tss.MiniProject.FoodOrderingSystem.model.order.*;
import com.tss.MiniProject.FoodOrderingSystem.repository.*;
import com.tss.MiniProject.FoodOrderingSystem.util.ValidationUtil;

import java.util.*;
import java.util.Map;
import java.util.Random;

public class OrderService {

    private OrderRepository orderRepo;
    private OrderItemRepository orderItemRepo;
    private DeliveryAgentRepository agentRepo;
    private CustomerRepository customerRepo;
    private FoodItemRepository foodItemRepository;
    private CartRepository cartRepository;
    private CartItemRepository cartItemRepository;

    public OrderService(OrderRepository orderRepo,
                        OrderItemRepository orderItemRepo,
                        DeliveryAgentRepository agentRepo,
                        CustomerRepository customerRepo ,
                        FoodItemRepository foodItemRepository,
                        CartRepository cartRepository,
                        CartItemRepository cartItemRepository)
    {

        this.orderRepo = orderRepo;
        this.orderItemRepo = orderItemRepo;
        this.agentRepo = agentRepo;
        this.customerRepo = customerRepo;
        this.foodItemRepository = foodItemRepository;
        this.cartRepository=cartRepository;
        this.cartItemRepository = cartItemRepository;
    }

    public Map<Integer, Integer> getItemIdQty(Integer orderId) {

        List<OrderItem> items = orderItemRepo.findByOrderId(orderId);

        Map<Integer, Integer> map = new HashMap<>();

        for (OrderItem item : items) {
            map.put(item.getFoodItemId(), item.getQuantity());
        }

        return map;
    }

    public Order createOrderFromCart(String customerId,
                                     int addressId,
                                     double finalAmount) {

        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Invalid customer ID");
        }

        if (addressId <= 0) {
            throw new IllegalArgumentException("Invalid address ID");
        }

        int custId = Integer.parseInt(customerId);

        // FETCH CART
        Cart cart = cartRepository.findByCustomerId(custId);

        if (cart == null) {
            throw new RuntimeException("Cart not found");
        }

        // FETCH CART ITEMS
        List<CartItem> cartItems = cartItemRepository.findByCartId(cart.getCartId());

        if (cartItems == null || cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        double totalAmount = 0;

        for (CartItem item : cartItems) {
            double price = foodItemRepository.findPriceById(item.getFoodItemId());

            if (price <= 0) {
                throw new RuntimeException("Invalid price for item ID: " + item.getFoodItemId());
            }

            totalAmount += price * item.getQuantity();
        }

        // CREATE ORDER
        Order order = new Order();

        order.setCustomerId(String.valueOf(custId));
        order.setDeliveryAddressId(addressId);
        order.setTotalAmount(totalAmount);
        order.setFinalAmount(finalAmount);
        order.setStatus(OrderStatus.PLACED);

        // SAVE ORDER
        int orderId = orderRepo.save(order);

        if (orderId == -1) {
            throw new RuntimeException("Failed to save order");
        }

        order.setOrderId(orderId);

        // SAVE ORDER ITEMS
        for (CartItem item : cartItems) {

            double price = foodItemRepository.findPriceById(item.getFoodItemId());

            orderItemRepo.save(
                    orderId,
                    item.getFoodItemId(),
                    item.getQuantity(),
                    price
            );
        }

        // CLEAR CART
        cartItemRepository.clearCart(cart.getCartId());

        return order;
    }

    // GET ALL ORDERS
    public List<Order> viewAllOrders() {

        List<Order> orders = orderRepo.findAll();

        return orders;
    }

    // GET ORDER
    public Order getOrderById(Integer orderId) {

        Order order = orderRepo.findById(orderId);

        if (order == null) {
            throw new RuntimeException("Order not found");
        }

        return order;
    }

    // CUSTOMER ORDERS
    public List<Order> getCustomerOrders(String customerId) {
        return orderRepo.findByCustomerId(customerId);
    }

    // ASSIGN AGENT
    public void assignOrder(Integer orderId) {

        Order order = getOrderById(orderId);

        if (order.getStatus() != OrderStatus.PLACED) {
            throw new RuntimeException("Order not in PLACED state");
        }

        DeliveryAgent agent = agentRepo.findLeastBusyAgent();

        if (agent == null) {
            throw new RuntimeException("No agents available");
        }

        // Assign agent
        orderRepo.assignAgent(orderId, agent.getId());
        orderRepo.updateStatus(orderId, OrderStatus.ASSIGNED);

        order.setDeliveryAgentId(agent.getId());
        order.setStatus(OrderStatus.ASSIGNED);

        // mark as busy
         agentRepo.updateAvailability(agent.getId(), false);
    }

    // CANCEL ORDER
    public void cancelOrder(Integer orderId) {

        Order order = getOrderById(orderId);

        if (!order.getStatus().canCancel()) {
            throw new RuntimeException("Cannot cancel this order");
        }

        orderRepo.updateStatus(orderId, OrderStatus.CANCELLED);
    }

    public List<Order> getUserOrderHistory(String customerId) {
        return orderRepo.findByCustomerId(customerId);
    }

    public List<Order> getOrdersByAgentAndStatus(String agentId, OrderStatus orderStatus) {
        return orderRepo.findByAgentIdAndStatus(agentId , orderStatus);
    }

    // Orders assigned but not delivered yet
    public List<Order> getOrdersAssignedToAgent(String agentId) {
        return orderRepo.findByAgentIdAndStatus(agentId, OrderStatus.ASSIGNED);
    }

    // Orders delivered by agent
    public List<Order> getDeliveredOrders(String agentId) {
        return orderRepo.findByAgentIdAndStatus(agentId, OrderStatus.DELIVERED);
    }

    // Agent accepts the order and mark as OUT_FOR_DELIVERY
    public void markOutForDelivery(String agentId, Integer orderId) {

        Order order = getOrderById(orderId);

//        if ( order.getDeliveryAgentId() != agentId) {
//            throw new RuntimeException("Unauthorized agent");
//        }

        if (order.getStatus() != OrderStatus.ASSIGNED) {
            throw new RuntimeException("Order not in ASSIGNED state");
        }

        orderRepo.updateStatus(orderId, OrderStatus.OUT_FOR_DELIVERY);

    }

    // Mark as delivered
    public Order markDelivered(String agentId, Integer orderId) {

        Order order = getOrderById(orderId);

        if (order.getStatus() != OrderStatus.OUT_FOR_DELIVERY) {
            throw new RuntimeException("Order not out for delivery");
        }

        orderRepo.updateStatus(orderId, OrderStatus.DELIVERED);

        agentRepo.updateEarnings(agentId, 300);

        boolean hasActiveOrders = orderRepo.existsActiveOrders(agentId);

        if (!hasActiveOrders) {
            agentRepo.updateAvailability(agentId, true);
        }
        return order;
    }

    public void removeOrder(Integer orderId) {
        orderRepo.removeOrder(orderId);
    }

    public void handleTrackOrder(Scanner sc, Customer currentCustomer) {

        System.out.print("\nEnter Order ID to track: ");
        Integer oid = ValidationUtil.getValidInt(sc , "Order ID" , 0);

        // Fetch order from DB
        Order order = orderRepo.findById(oid);

        // check ownership
        if (order == null)
        {
            System.out.println("Order not found.");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("ORDER TRACKING: #" + order.getOrderId());
        System.out.println("========================================");

        System.out.println("Current Status : " + order.getStatus());

        System.out.println("Order Date : " + order.getCreatedAt()
                .format(java.time.format.DateTimeFormatter.ofPattern("dd MMM, hh:mm a")));

        System.out.println("Final Amount : ₹" + order.getFinalAmount());

        System.out.println("\nDELIVERY Agent");
        System.out.println("----------------------------------------");

        if (order.getDeliveryAgentId() != null) {

            DeliveryAgent agent = agentRepo
                    .findById(order.getDeliveryAgentId());

            if (agent != null) {
                System.out.println("Assigned Delivery Agent");
                System.out.println("Name : " + agent.getName());
                System.out.println("Contact : " + agent.getPhoneNumber());
            } else {
                System.out.println("Agent assigned but details unavailable.");
            }

        } else {
            System.out.println("Searching for delivery partner...");
        }

        System.out.println("========================================");
    }

    public void handleCancelOrder(Scanner sc, Customer currentCustomer) {

        System.out.print("Enter Order ID to cancel: ");
        Integer oid =ValidationUtil.getValidInt(sc , "Order Id" , 0);

        // Fetch from DB
        Order order = orderRepo.findById(oid);

        // check ownership
        if (order == null){
            System.out.println("Order not found.");
            return;
        }

        boolean isPlaced = order.getStatus() == OrderStatus.PLACED;
        boolean hasNoAgent = (order.getDeliveryAgentId() == null);

        if (isPlaced && hasNoAgent) {

            System.out.print("Are you sure you want to cancel Order #" + oid + "? (yes/no): ");

            if (ValidationUtil.getValidBoolean(sc)) {

                // Update in DB
                orderRepo.updateStatus(oid, OrderStatus.CANCELLED);

                System.out.println("Order successfully cancelled. Refund initiated.");

//                notificationService.notifyUser(
//                        currentCustomer,
//                        "You cancelled order #" + oid + ". Refund initiated."
//                );
            }

        } else {
            System.out.println("Cannot cancel this order.");
        }
    }


    public List<Map.Entry<String, Integer>> getMostFrequentItems(int limit) {
        return orderItemRepo.getTopSellingItems(limit);
    }

    public List<Map.Entry<String, Integer>> getMostFrequentCustomers(int limit) {
        return orderItemRepo.getTopCustomers(limit);
    }

}