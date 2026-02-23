package com.tnsif.food.services;

import java.util.ArrayList;
import java.util.List;

import com.tnsif.food.entities.FoodItem;
import com.tnsif.food.entities.Restaurant;

public class FoodService {

    private List<Restaurant> restaurants = new ArrayList<>();

    public void addRestaurant(Restaurant restaurant) {
        restaurants.add(restaurant);
    }

    public List<Restaurant> getRestaurants() {
        return restaurants;
    }

    public void addFoodItemToRestaurant(int restaurantId, FoodItem foodItem) {
        for (Restaurant r : restaurants) {
            if (r.getRestaurantId() == restaurantId) {
                r.addFoodItem(foodItem);
            }
        }
    }

    public void removeFoodItemFromRestaurant(int restaurantId, int foodId) {
        for (Restaurant r : restaurants) {
            if (r.getRestaurantId() == restaurantId) {
                r.removeFoodItem(foodId);
            }
        }
    }

    public List<FoodItem> getAllFoodItems() {
        List<FoodItem> allItems = new ArrayList<>();
        for (Restaurant r : restaurants) {
            allItems.addAll(r.getMenu());
        }
        return allItems;
    }
}