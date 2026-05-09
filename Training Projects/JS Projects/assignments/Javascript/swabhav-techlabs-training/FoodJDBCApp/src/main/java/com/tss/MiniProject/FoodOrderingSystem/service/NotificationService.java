package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderObserver;

import java.util.HashSet;
import java.util.Set;

public class NotificationService {

    //Use Set to avoid duplicates
    private final Set<OrderObserver> customerObservers = new HashSet<>();
    private final Set<OrderObserver> agentObservers = new HashSet<>();
    private final Set<OrderObserver> adminObservers = new HashSet<>();

    // ================= SUBSCRIBE =================

    public void subscribeCustomer(OrderObserver observer) {
        if (observer != null) {
            customerObservers.add(observer);
        }
    }

    public void subscribeAgent(OrderObserver observer) {
        if (observer != null) {
            agentObservers.add(observer);
        }
    }

    public void subscribeAdmin(OrderObserver observer) {
        if (observer != null) {
            adminObservers.add(observer);
        }
    }

    // ================= UNSUBSCRIBE =================

    public void unsubscribeCustomer(OrderObserver observer) {
        customerObservers.remove(observer);
    }

    public void unsubscribeAgent(OrderObserver observer) {
        agentObservers.remove(observer);
    }

    public void unsubscribeAdmin(OrderObserver observer) {
        adminObservers.remove(observer);
    }

    // ================= NOTIFY =================

    public void notifyUser(Customer user, String message) {
        if (user != null && message != null) {
            user.update(message);
        }
    }

    public void notifyAgents(String message) {
        if (message == null) return;

        for (OrderObserver observer : agentObservers) {
            observer.update(message);
        }
    }

    public void notifyAdmins(String message) {
        if (message == null) return;

        for (OrderObserver observer : adminObservers) {
            observer.update(message);
        }
    }

    public void notifyCustomers(String message) {
        if (message == null) return;

        for (OrderObserver observer : customerObservers) {
            observer.update(message);
        }
    }

    // ================= BROADCAST =================

    public void notifyAllUsers(String status, String orderId) {

        String msg = "Order #" + orderId + " is now: " + status;

        notifyCustomers(msg);
        notifyAgents(msg);
        notifyAdmins(msg);
    }
}