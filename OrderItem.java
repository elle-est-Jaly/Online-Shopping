package com.onlineshopping;

public class OrderItem {

    Product product;
    int quantity;
    double price;

    OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        this.price = product.price;
    }

    double getSubtotal() {
        return price * quantity;
    }

    void displayItem() {
        System.out.println("Product: " + product.name);
        System.out.println("Quantity: " + quantity);
        System.out.println("Subtotal: " + getSubtotal());
    }
}