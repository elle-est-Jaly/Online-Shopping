package com.onlineshopping;

public class Admin extends User {

    Admin(String username, String password, String name) {
        super(username, password, name);
    }

    void addProduct(Product product) {
        AppData.products.add(product);
        System.out.println("Product added successfully!");
    }

    void removeProduct(Product product) {
        AppData.products.remove(product);
        System.out.println("Product removed successfully!");
    }

    void viewOrders() {
        AppData.displayOrders();
    }
}