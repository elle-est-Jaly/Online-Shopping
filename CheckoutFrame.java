package com.onlineshopping;

import javax.swing.*;
import java.awt.*;

public class CheckoutFrame extends JFrame {

    Customer customer;
    JComboBox<String> paymentBox;

    CheckoutFrame(Customer customer) {
        this.customer = customer;

        setTitle("Checkout");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("CHECKOUT", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel totalLabel = new JLabel(
                "Total Amount: Tk " + customer.cart.calculateTotal()
        );

        paymentBox = new JComboBox<>(
                new String[]{"Cash on Delivery", "Demo Card Payment"}
        );

        JButton placeOrderButton = new JButton("Place Order");

        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));

        panel.add(totalLabel);
        panel.add(paymentBox);
        panel.add(placeOrderButton);

        add(title, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        placeOrderButton.addActionListener(e -> placeOrder());

        setVisible(true);
    }

    void placeOrder() {

        Payment payment;

        if (paymentBox.getSelectedIndex() == 0) {
            payment = new CashOnDelivery();
        } else {
            payment = new DemoCardPayment();
        }

        int orderId = AppData.orders.size() + 101;

        Order order = new Order(
                orderId, customer, customer.cart, payment
        );

        if (order.placeOrder()) {

            String receipt = ReceiptBuilder.createReceipt(order);

            JTextArea area = new JTextArea(receipt);
            area.setEditable(false);

            JOptionPane.showMessageDialog(
                    this,
                    new JScrollPane(area),
                    "Order Receipt",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();
        }
    }
}