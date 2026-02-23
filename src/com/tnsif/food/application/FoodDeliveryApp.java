// Mini Project - Online Food Delivery System
// Name: Guru Sathvik
// TNSIF ID : T150100725
// TNS Foundation - Core Java Case Study

package com.tnsif.food.application;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

import com.tnsif.food.entities.*;
import com.tnsif.food.services.*;

public class FoodDeliveryApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CustomerService customerService = new CustomerService();
        FoodService foodService = new FoodService();
        OrderService orderService = new OrderService();

        int choice;

        do {
            System.out.println("\n1. Admin Menu");
            System.out.println("2. Customer Menu");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    adminMenu(sc, foodService, orderService);
                    break;

                case 2:
                    customerMenu(sc, customerService, foodService, orderService);
                    break;

                case 3:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 3);
    }

    // ---------------- ADMIN MENU ----------------
    public static void adminMenu(Scanner sc, FoodService foodService, OrderService orderService) {

        int choice;

        do {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Restaurant");
            System.out.println("2. Add Food Item");
            System.out.println("3. View Restaurants");
            System.out.println("4. Add Delivery Agent");
            System.out.println("5. Assign Agent to Order");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Restaurant ID: ");
                    int rid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Restaurant Name: ");
                    String rname = sc.nextLine();
                    foodService.addRestaurant(new Restaurant(rid, rname));
                    System.out.println("Restaurant Added!");
                    break;

                case 2:
                    System.out.print("Enter Restaurant ID: ");
                    int restId = sc.nextInt();
                    System.out.print("Enter Food ID: ");
                    int fid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Food Name: ");
                    String fname = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    foodService.addFoodItemToRestaurant(restId,
                            new FoodItem(fid, fname, price));
                    System.out.println("Food Item Added!");
                    break;

                case 3:
                    for (Restaurant r : foodService.getRestaurants()) {
                        System.out.println(r);
                        for (FoodItem f : r.getMenu()) {
                            System.out.println("   " + f);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Agent ID: ");
                    int aid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Agent Name: ");
                    String aname = sc.nextLine();
                    System.out.print("Enter Contact No: ");
                    long contact = sc.nextLong();

                    orderService.addDeliveryAgent(
                            new DeliveryAgent(aid, aname, contact));
                    System.out.println("Agent Added!");
                    break;

                case 5:
                    System.out.print("Enter Order ID: ");
                    int orderId = sc.nextInt();
                    System.out.print("Enter Agent ID: ");
                    int agentId = sc.nextInt();
                    orderService.assignAgentToOrder(orderId, agentId);
                    System.out.println("Agent Assigned!");
                    break;

                case 6:
                    System.out.println("Exiting Admin...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);
    }

    // ---------------- CUSTOMER MENU ----------------
    public static void customerMenu(Scanner sc,
                                    CustomerService customerService,
                                    FoodService foodService,
                                    OrderService orderService) {

        int choice;

        do {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. Register Customer");
            System.out.println("2. View Food Items");
            System.out.println("3. Add to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Place Order");
            System.out.println("6. View Orders");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter User ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Username: ");
                    String uname = sc.nextLine();
                    System.out.print("Enter Contact No: ");
                    long cno = sc.nextLong();

                    customerService.addCustomer(
                            new Customer(uid, uname, cno));
                    System.out.println("Customer Registered!");
                    break;

                case 2:
                    for (Restaurant r : foodService.getRestaurants()) {
                        System.out.println(r);
                        for (FoodItem f : r.getMenu()) {
                            System.out.println("   " + f);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Customer ID: ");
                    int custId = sc.nextInt();
                    Customer customer = customerService.getCustomerById(custId);

                    if (customer == null) {
                        System.out.println("Customer not found!");
                        break;
                    }

                    System.out.print("Enter Food ID: ");
                    int foodId = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    for (FoodItem f : foodService.getAllFoodItems()) {
                        if (f.getId() == foodId) {
                            customer.getCart().addItem(f, qty);
                            System.out.println("Added to Cart!");
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Customer ID: ");
                    int cid = sc.nextInt();
                    Customer c = customerService.getCustomerById(cid);

                    if (c != null) {
                        System.out.println("Cart Items:");
                        for (Map.Entry<FoodItem, Integer> entry :
                                c.getCart().getItems().entrySet()) {
                            System.out.println(entry.getKey().getName()
                                    + " x " + entry.getValue());
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter Customer ID: ");
                    int id = sc.nextInt();
                    Customer cust = customerService.getCustomerById(id);

                    if (cust != null) {
                        int orderId = orderService.getOrders().size() + 1;
                        FoodOrder order = new FoodOrder(orderId, cust);

                        for (Map.Entry<FoodItem, Integer> entry :
                                cust.getCart().getItems().entrySet()) {
                            order.addItem(entry.getKey(), entry.getValue());
                        }

                        orderService.placeOrder(order);
                        System.out.println("Order Placed! Order ID: " + orderId);
                    }
                    break;

                case 6:
                    for (FoodOrder o : orderService.getOrders()) {
                        System.out.println(o);
                    }
                    break;

                case 7:
                    System.out.println("Exiting Customer...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 7);
    }
}