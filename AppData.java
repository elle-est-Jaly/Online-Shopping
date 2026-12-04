package com.onlineshopping;

import java.util.ArrayList;

public class AppData {

    static ArrayList<Product> products = new ArrayList<>();

    static ArrayList<Customer> customers = new ArrayList<>();

    static ArrayList<Order> orders = new ArrayList<>();

    static Admin admin = new Admin("admin", "admin123", "Administrator");

    static void loadProducts() {

        products.add(new Product(1, "Laptop", "Electronics", 65000, 10));

        products.add(new Product(2, "Headphone", "Electronics", 1500, 20));

        products.add(new Product(3, "T-Shirt", "Clothing", 800, 30));

        products.add(new Product(4, "Watch", "Accessories", 2500, 15));

        products.add(new Product(5, "Shoes", "Fashion", 3000, 12));
    }

    static void displayOrders() {

        if (orders.isEmpty()) {
            System.out.println("No orders available!");
            return;
        }

        for (Order order : orders) {
            order.displayOrder();
        }
    }
}