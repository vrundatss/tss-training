package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;

import java.util.List;

public interface DeliveryAgentRepository {

//    List<DeliveryAgent> findAllDeliveryAgents();

    int saveDeliveryAgent(DeliveryAgent deliveryAgent);

    DeliveryAgent findById(String id);


    DeliveryAgent findLeastBusyAgent();

    void updateAvailability(String agentId, boolean status);

    void updateEarnings(String agentId, double amount);

    List<DeliveryAgent> findAvailableAgents();

    double getTotalEarnings();
}
