package com.tnsif.food.entities;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {

    private int restaurantId;
    private String name;
    private List<FoodItem> menu = new ArrayList<>();

    public Restaurant(int restaurantId, String name) {
        this.restaurantId = restaurantId;
        this.name = name;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public String getName() {
        return name;
    }

    public List<FoodItem> getMenu() {
        return menu;
    }

    public void addFoodItem(FoodItem item) {
        menu.add(item);
    }

    public void removeFoodItem(int foodId) {
        menu.removeIf(f -> f.getId() == foodId);
    }

    @Override
    public String toString() {
        return "Restaurant [id=" + restaurantId + ", name=" + name + "]";
    }
}