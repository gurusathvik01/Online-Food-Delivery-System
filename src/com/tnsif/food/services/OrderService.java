package com.tnsif.food.services;

import java.util.ArrayList;
import java.util.List;

import com.tnsif.food.entities.DeliveryAgent;
import com.tnsif.food.entities.FoodOrder;

public class OrderService {

    private List<FoodOrder> orders = new ArrayList<>();
    private List<DeliveryAgent> agents = new ArrayList<>();

    public void placeOrder(FoodOrder order) {
        orders.add(order);
    }

    public List<FoodOrder> getOrders() {
        return orders;
    }

    public void addDeliveryAgent(DeliveryAgent agent) {
        agents.add(agent);
    }

    public List<DeliveryAgent> getAgents() {
        return agents;
    }

    public void assignAgentToOrder(int orderId, int agentId) {
        FoodOrder foundOrder = null;
        DeliveryAgent foundAgent = null;

        for (FoodOrder o : orders) {
            if (o.getOrderId() == orderId) {
                foundOrder = o;
                break;
            }
        }

        for (DeliveryAgent a : agents) {
            if (a.getAgentId() == agentId) {
                foundAgent = a;
                break;
            }
        }

        if (foundOrder != null && foundAgent != null) {
            foundOrder.setAgent(foundAgent);
        }
    }
}