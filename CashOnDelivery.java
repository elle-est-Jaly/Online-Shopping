package com.onlineshopping;

public class CashOnDelivery extends Payment {

    @Override
    boolean pay(double amount) {
        System.out.println("Payment Method: Cash on Delivery");
        System.out.println("Amount: " + amount);
        System.out.println("Payment will be collected on delivery.");

        return true;
    }
}