package com.tnsif.food.entities;

import java.util.HashMap;
import java.util.Map;

public class FoodOrder {

    private int orderId;
    private Customer customer;
    private Map<FoodItem, Integer> items = new HashMap<>();
    private String status = "Pending";
    private DeliveryAgent agent;

    public FoodOrder(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
    }

    public int getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Map<FoodItem, Integer> getItems() {
        return items;
    }

    public void addItem(FoodItem item, int quantity) {
        items.put(item, quantity);
    }

    public void setAgent(DeliveryAgent agent) {
        this.agent = agent;
    }

    public DeliveryAgent getAgent() {
        return agent;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "FoodOrder [orderId=" + orderId +
                ", customer=" + customer.getUsername() +
                ", status=" + status +
                ", deliveryAgent=" +
                (agent != null ? agent.getName() : "Not Assigned") + "]";
    }
}