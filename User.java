package com.onlineshopping;

public class User {
    String username;
    String password;
    String name;

    User(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Username: " + username);
    }
}