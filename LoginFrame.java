package com.onlineshopping;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.EmptyBorder;

public class LoginFrame extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    LoginFrame() {
        setTitle("Online Shopping - Login");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JLabel title = new JLabel("ONLINE SHOPPING", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");

        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 15));
        inputPanel.add(new JLabel("Username:"));
        inputPanel.add(usernameField);
        inputPanel.add(new JLabel("Password:"));
        inputPanel.add(passwordField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 20));
        mainPanel.setBorder(new EmptyBorder(25, 30, 25, 30));

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(inputPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loginButton.addActionListener(e -> login());

        registerButton.addActionListener(e -> {
            new RegisterFrame();
            dispose();
        });

        setVisible(true);
    }

    void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.equals(AppData.admin.username)
                && password.equals(AppData.admin.password)) {

            new AdminFrame();
            dispose();
            return;
        }

        for (Customer customer : AppData.customers) {
            if (customer.username.equals(username)
                    && customer.password.equals(password)) {

                new CustomerFrame(customer);
                dispose();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Invalid username or password!");
    }
}