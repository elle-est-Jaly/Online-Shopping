package com.onlineshopping;

import java.util.ArrayList;

public class Order {
    int orderId;
    Customer customer;
    ArrayList<OrderItem> items = new ArrayList<>();
    double total;
    Payment payment;
    boolean placed = false;

    Order(int orderId, Customer customer, Cart cart, Payment payment) {
        this.orderId = orderId;
        this.customer = customer;
        this.payment = payment;

        for (CartItem item : cart.items) {
            items.add(new OrderItem(item.product, item.quantity));
        }

        total = cart.calculateTotal();
    }

    boolean placeOrder() {
        if (placed) {
            System.out.println("Order already placed!");
            return false;
        }

        if (items.isEmpty()) {
            System.out.println("Cart is empty!");
            return false;
        }

        for (OrderItem item : items) {
            if (item.product.stock < item.quantity) {
                System.out.println("Insufficient stock for " + item.product.name);
                return false;
            }
        }

        boolean successful = payment.pay(total);

        if (successful) {
            for (OrderItem item : items) {
                item.product.stock -= item.quantity;
            }

            AppData.orders.add(this);
            customer.cart.clearCart();

            placed = true;

            System.out.println("Order placed successfully!");
            return true;
        }

        System.out.println("Payment failed!");
        return false;
    }

    void displayOrder() {
        System.out.println("\nOrder ID: " + orderId);
        System.out.println("Customer: " + customer.name);

        for (OrderItem item : items) {
            item.displayItem();
        }

        System.out.println("Total Amount: " + total);
    }
}
