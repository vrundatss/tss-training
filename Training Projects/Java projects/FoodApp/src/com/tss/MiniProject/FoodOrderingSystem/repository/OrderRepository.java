package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.data.DataStore;
import com.tss.MiniProject.FoodOrderingSystem.model.Order.Order;

import java.util.concurrent.ConcurrentMap;

public class OrderRepository extends GenericBaseRepository<Order> {

    private final DataStore dataStore = DataStore.getInstance();

    @Override
    protected ConcurrentMap<String, Order> getStore() {
        return dataStore.getOrders();
    }

    @Override
    protected String getId(Order order) {
        return order.getId();
    }
}