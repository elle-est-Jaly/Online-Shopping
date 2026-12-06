package com.onlineshopping;

public class ReceiptBuilder {

    static String createReceipt(Order order) {

        String receipt = "===== SHOPPING RECEIPT =====\n\n";

        receipt += "Order ID: " + order.orderId + "\n";
        receipt += "Customer: " + order.customer.name + "\n\n";

        for (OrderItem item : order.items) {
            receipt += item.product.name + " x "
                    + item.quantity + "\n";

            receipt += "Subtotal: Tk "
                    + item.getSubtotal() + "\n\n";
        }

        receipt += "Total Amount: Tk " + order.total + "\n";
        receipt += "Payment: " + order.payment.getClass().getSimpleName() + "\n";
        receipt += "\nThank you for shopping!";

        return receipt;
    }
}
