package com.tnsif.food.entities;

public class DeliveryAgent {

    private int agentId;
    private String name;
    private long contactNo;

    public DeliveryAgent(int agentId, String name, long contactNo) {
        this.agentId = agentId;
        this.name = name;
        this.contactNo = contactNo;
    }

    public int getAgentId() {
        return agentId;
    }

    public String getName() {
        return name;
    }

    public long getContactNo() {
        return contactNo;
    }

    @Override
    public String toString() {
        return "DeliveryAgent [id=" + agentId + ", name=" + name + "]";
    }
}