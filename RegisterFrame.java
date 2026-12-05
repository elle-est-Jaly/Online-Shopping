package com.onlineshopping;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {

    JTextField nameField;
    JTextField usernameField;
    JPasswordField passwordField;

    RegisterFrame() {
        setTitle("Customer Registration");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        nameField = new JTextField();
        usernameField = new JTextField();
        passwordField = new JPasswordField();

        JButton registerButton = new JButton("Create Account");
        JButton backButton = new JButton("Back to Login");

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        panel.add(new JLabel("Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Username:"));
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        panel.add(registerButton);
        panel.add(backButton);

        add(new JLabel("CUSTOMER REGISTRATION", JLabel.CENTER), BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        registerButton.addActionListener(e -> register());

        backButton.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        setVisible(true);
    }

    void register() {
        String name = nameField.getText();
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (name.isEmpty() || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        for (Customer customer : AppData.customers) {
            if (customer.username.equals(username)) {
                JOptionPane.showMessageDialog(this, "Username already exists!");
                return;
            }
        }

        Customer customer = new Customer(username, password, name);
        AppData.customers.add(customer);

        JOptionPane.showMessageDialog(this, "Registration successful!");

        new LoginFrame();
        dispose();
    }
}