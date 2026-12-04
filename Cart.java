package com.onlineshopping;

import java.util.ArrayList;

public class Cart {

    ArrayList<CartItem> items = new ArrayList<>();

    void addProduct(Product product, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        if (product.stock < quantity) {
            System.out.println("Not enough stock!");
            return;
        }

        for (CartItem item : items) {
            if (item.product.id == product.id) {
                item.quantity += quantity;
                System.out.println("Cart updated successfully!");
                return;
            }
        }

        items.add(new CartItem(product, quantity));
        System.out.println("Product added to cart!");
    }

    void removeProduct(int productId) {

        items.removeIf(item -> item.product.id == productId);

        System.out.println("Product removed from cart!");
    }

    double calculateTotal() {

        double total = 0;

        for (CartItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    void displayCart() {

        if (items.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        for (CartItem item : items) {
            item.displayItem();
        }

        System.out.println("Total: " + calculateTotal());
    }

    void clearCart() {
        items.clear();
    }
}