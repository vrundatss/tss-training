package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.data.DataStore;
import com.tss.MiniProject.FoodOrderingSystem.model.Order.OrderObserver;

import java.util.List;

public class ObserverRepository {

    private final DataStore dataStore = DataStore.getInstance();

    // CUSTOMER OBSERVERS
    public void addCustomerObserver(OrderObserver observer) {
        dataStore.getCustomerObservers().add(observer);
    }

    public List<OrderObserver> getCustomerObservers() {
        return dataStore.getCustomerObservers();
    }

    public void removeCustomerObserver(OrderObserver observer) {
        dataStore.getCustomerObservers().remove(observer);
    }

    // DELIVERY AGENT OBSERVERS
    public void addAgentObserver(OrderObserver observer) {
        dataStore.getAgentObservers().add(observer);
    }

    public List<OrderObserver> getAgentObservers() {
        return dataStore.getAgentObservers();
    }

    public void removeAgentObserver(OrderObserver observer) {
        dataStore.getAgentObservers().remove(observer);
    }

    // ADMIN OBSERVERS
    public void addAdminObserver(OrderObserver observer) {
        dataStore.getAdminObservers().add(observer);
    }

    public List<OrderObserver> getAdminObservers() {
        return dataStore.getAdminObservers();
    }

    public void removeAdminObserver(OrderObserver observer) {
        dataStore.getAdminObservers().remove(observer);
    }
}