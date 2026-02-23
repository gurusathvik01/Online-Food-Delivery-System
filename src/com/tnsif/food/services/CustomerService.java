package com.tnsif.food.services;

import java.util.ArrayList;
import java.util.List;

import com.tnsif.food.entities.Customer;

public class CustomerService {

    private List<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public Customer getCustomerById(int userId) {
        for (Customer c : customers) {
            if (c.getUserId() == userId) {
                return c;
            }
        }
        return null;
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }
}