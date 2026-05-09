package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderItem;
import java.util.*;

public interface OrderItemRepository {
    void save(int orderId, int foodItemId, int quantity, double price);
//    void deleteByOrderId(Integer orderId);

    List<OrderItem> findByOrderId(Integer orderId);

    List<Map.Entry<String, Integer>> getTopSellingItems(int limit);

    List<Map.Entry<String, Integer>> getTopCustomers(int limit);
}
