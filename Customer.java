package com.onlineshopping;

    public class Customer extends User {

        Cart cart;

        Customer(String username, String password, String name) {
            super(username, password, name);
            cart = new Cart();
        }

        void viewProducts() {
            System.out.println("Viewing available products...");
        }

        void addToCart(Product product, int quantity) {
            cart.addProduct(product, quantity);
        }

        void viewCart() {
            cart.displayCart();
        }
    }

