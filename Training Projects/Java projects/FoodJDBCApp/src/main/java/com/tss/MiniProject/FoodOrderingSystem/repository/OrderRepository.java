package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.model.order.Order;
import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderStatus;

import java.util.List;

public interface OrderRepository {
    int save(Order order);

    Order findById(Integer id);

    List<Order> findByCustomerId(String customerId);

    List<Order> findAll();

    void updateStatus(Integer orderId, OrderStatus status);

//    void updateOrderAssignment(int orderId, int agentId);

    void assignAgent(Integer orderId, String agentId);

    void delete(Integer orderId);

    List<Order> findByAgentId(int agentId);
    List<Order> findByAgentIdAndStatus(String agentId, OrderStatus status);

    void removeOrder(Integer orderId);

    boolean existsActiveOrders(String agentId);
}
