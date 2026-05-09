package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.data.DataStore;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;

import java.util.concurrent.ConcurrentMap;

public class DeliveryAgentRepository extends GenericBaseRepository<DeliveryAgent> {

    private final DataStore dataStore = DataStore.getInstance();

    @Override
    protected ConcurrentMap<String, DeliveryAgent> getStore() {
        return dataStore.getAgents();
    }

    @Override
    protected String getId(DeliveryAgent agent) {
        return agent.getId();
    }
}