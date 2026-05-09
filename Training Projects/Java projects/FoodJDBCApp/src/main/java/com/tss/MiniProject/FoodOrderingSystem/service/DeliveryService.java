package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
import com.tss.MiniProject.FoodOrderingSystem.model.order.Order;
import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderStatus;
import com.tss.MiniProject.FoodOrderingSystem.repository.DeliveryAgentRepository;

import java.util.List;

public class DeliveryService {

    private DeliveryAgentRepository repo;
    private final OrderService orderService;
    private final CustomerService customerService;
    private final NotificationService notificationService;

    public DeliveryService(OrderService orderService, CustomerService customerService, NotificationService notificationService) {
        this.orderService = orderService;
        this.customerService = customerService;
        this.notificationService = notificationService;
    }

    public DeliveryService(DeliveryAgentRepository repo,
                           OrderService orderService ,
                           CustomerService customerService,
                           NotificationService notificationService) {
        this.repo = repo;
        this.orderService = orderService;
        this.customerService= customerService;
        this.notificationService = notificationService;
    }

    public DeliveryAgent getAgentById(int id){
        return repo.findById(String.valueOf(id));
    }

//    public List<Order> getPendingOrdersForAgent(String agentId){
//        return orderService.getOrdersAssignedToAgent(agentId);
//    }

    // Orders waiting for acceptance
    public List<Order> getAssignedOrders(String agentId, OrderStatus assigned) {
        return orderService.getOrdersByAgentAndStatus(agentId, assigned);
    }

    // Orders currently delivering
    public List<Order> getOutForDeliveryOrders(String agentId, OrderStatus outForDelivery) {
        return orderService.getOrdersByAgentAndStatus(agentId, outForDelivery);
    }

    public void acceptOrder(String agentId, Integer orderId){
        orderService.markOutForDelivery(agentId, orderId);
        System.out.println("Order is Out-for-Delivery...");

        Order order = orderService.getOrderById(orderId);

        Customer customer = customerService.getCustomerById(order.getCustomerId());

        notificationService.notifyUser(
                customer,
                "Your Order #" + orderId + " is Out for Delivery..."
        );
    }

    public void markDelivered(String agentId, Integer orderId){

        Order order = orderService.markDelivered(agentId, orderId);

//        if(order != null){
//            repo.updateEarnings(agentId, 300); // flat payout
//            System.out.println("300 rs. added to your wallet.");
//        }
        System.out.println("Order Delivered Successfully...");

        Customer customer = customerService.getCustomerById(order.getCustomerId());

        notificationService.notifyUser(
                customer,
                "Your Order #" + orderId + " is delivered successfully..."
        );

    }
    public void updateAgentStatus(String id, boolean b) {
        repo.updateAvailability(id, b);

    }
}