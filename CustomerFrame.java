package com.onlineshopping;

import javax.swing.*;
import java.awt.*;

public class CustomerFrame extends JFrame {

    Customer customer;
    JComboBox<String> productBox;
    JTextField quantityField;
    JTextArea cartArea;

    CustomerFrame(Customer customer) {
        this.customer = customer;

        setTitle("Customer Dashboard");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("Welcome, " + customer.name, JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        productBox = new JComboBox<>();

        for (Product product : AppData.products) {
            productBox.addItem(product.name + " - Tk " + product.price);
        }

        quantityField = new JTextField("1", 5);

        JButton addButton = new JButton("Add to Cart");
        JButton removeButton = new JButton("Remove Product");
        JButton refreshButton = new JButton("View Cart");
        JButton checkoutButton = new JButton("Checkout");

        cartArea = new JTextArea();
        cartArea.setEditable(false);
        cartArea.setFont(new Font("Arial", Font.PLAIN, 15));

        JPanel topPanel = new JPanel();

        topPanel.add(new JLabel("Select Product:"));
        topPanel.add(productBox);

        topPanel.add(new JLabel("Quantity:"));
        topPanel.add(quantityField);

        topPanel.add(addButton);
        topPanel.add(removeButton);
        topPanel.add(refreshButton);
        topPanel.add(checkoutButton);

        add(title, BorderLayout.NORTH);
        add(topPanel, BorderLayout.CENTER);
        add(new JScrollPane(cartArea), BorderLayout.SOUTH);

        addButton.addActionListener(e -> addToCart());

        removeButton.addActionListener(e -> removeFromCart());

        refreshButton.addActionListener(e -> showCart());

        checkoutButton.addActionListener(e -> {
            if (customer.cart.items.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Your cart is empty!"
                );
            } else {
                new CheckoutFrame(customer);
            }
        });

        showCart();
        setVisible(true);
    }

    void addToCart() {
        try {
            int index = productBox.getSelectedIndex();
            int quantity = Integer.parseInt(quantityField.getText());

            if (index < 0) {
                JOptionPane.showMessageDialog(
                        this, "No product selected!"
                );
                return;
            }

            Product product = AppData.products.get(index);

            customer.addToCart(product, quantity);

            showCart();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this, "Enter a valid quantity!"
            );
        }
    }

    void removeFromCart() {
        int index = productBox.getSelectedIndex();

        if (index < 0) {
            JOptionPane.showMessageDialog(
                    this, "No product selected!"
            );
            return;
        }

        Product product = AppData.products.get(index);

        customer.cart.removeProduct(product.id);

        showCart();
    }

    void showCart() {
        cartArea.setText("");

        if (customer.cart.items.isEmpty()) {
            cartArea.setText("Your cart is empty!");
            return;
        }

        for (CartItem item : customer.cart.items) {
            cartArea.append(
                    item.product.name + " x " + item.quantity + "\n"
            );

            cartArea.append(
                    "Subtotal: Tk " + item.getSubtotal() + "\n\n"
            );
        }

        cartArea.append(
                "Total Price: Tk " + customer.cart.calculateTotal()
        );
    }
}