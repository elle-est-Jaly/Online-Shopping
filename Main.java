package com.onlineshopping;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {

        AppData.loadProducts();

        SwingUtilities.invokeLater(() -> {
            new LoginFrame();
        });
    }
}
