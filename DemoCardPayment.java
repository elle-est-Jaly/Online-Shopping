package com.onlineshopping;

public class DemoCardPayment extends Payment {

    @Override
    boolean pay(double amount) {
        System.out.println("Payment Method: Demo Card Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Demo payment successful!");

        return true;
    }
}