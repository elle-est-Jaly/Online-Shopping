package com.onlineshopping;

import javax.swing.*;
import java.awt.*;

public class AdminFrame extends JFrame {

    DefaultListModel<String> model;
    JList<String> productList;

    AdminFrame() {
        setTitle("Admin Dashboard");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("ADMIN DASHBOARD", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        model = new DefaultListModel<>();
        productList = new JList<>(model);

        JButton addButton = new JButton("Add Product");
        JButton removeButton = new JButton("Remove Product");
        JButton orderButton = new JButton("View Orders");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(orderButton);

        add(title, BorderLayout.NORTH);
        add(new JScrollPane(productList), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addProduct());
        removeButton.addActionListener(e -> removeProduct());
        orderButton.addActionListener(e -> viewOrders());

        refreshProducts();

        setVisible(true);
    }

    void refreshProducts() {
        model.clear();

        for (Product product : AppData.products) {
            model.addElement(
                    product.id + " - " + product.name
                            + " - Tk " + product.price
                            + " - Stock: " + product.stock
            );
        }
    }

    void addProduct() {
        try {
            String name = JOptionPane.showInputDialog(this, "Product Name:");
            if (name == null || name.trim().isEmpty()) return;

            String category = JOptionPane.showInputDialog(this, "Category:");
            if (category == null || category.trim().isEmpty()) return;

            double price = Double.parseDouble(
                    JOptionPane.showInputDialog(this, "Price:")
            );

            int stock = Integer.parseInt(
                    JOptionPane.showInputDialog(this, "Stock:")
            );

            if (price <= 0 || stock < 0) {
                JOptionPane.showMessageDialog(this, "Invalid price or stock!");
                return;
            }

            int id = 1;

            for (Product product : AppData.products) {
                id = Math.max(id, product.id + 1);
            }

            Product product = new Product(id, name, category, price, stock);

            AppData.admin.addProduct(product);

            refreshProducts();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter valid numbers!");
        }
    }

    void removeProduct() {
        int index = productList.getSelectedIndex();

        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Select a product!");
            return;
        }

        Product product = AppData.products.get(index);

        AppData.admin.removeProduct(product);

        refreshProducts();
    }

    void viewOrders() {
        StringBuilder details = new StringBuilder();

        if (AppData.orders.isEmpty()) {
            details.append("No orders available!");
        } else {
            for (Order order : AppData.orders) {
                details.append("Order ID: ")
                        .append(order.orderId)
                        .append("\nCustomer: ")
                        .append(order.customer.name)
                        .append("\nTotal: Tk ")
                        .append(order.total)
                        .append("\n----------------------\n");
            }
        }

        JTextArea area = new JTextArea(details.toString());
        area.setEditable(false);

        JOptionPane.showMessageDialog(
                this,
                new JScrollPane(area),
                "All Orders",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}