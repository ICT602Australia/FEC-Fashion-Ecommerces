package service;

import model.Order;

/**
 * EmailNotification - concrete implementation of OrderObserver.
 * Part of the Observer Pattern for order status notifications.
 * Notifies customers via email when order status changes.
 * Satisfies FR8 - Order Tracking.
 */
public class EmailNotification implements OrderObserver {

    private String recipientEmail;
    private String recipientName;

    // Constructor
    public EmailNotification(String recipientEmail,
                             String recipientName) {
        this.recipientEmail = recipientEmail;
        this.recipientName  = recipientName;
    }

    /**
     * Triggered when order status changes.
     * Sends an email notification to the customer.
     * @param order The updated order
     */
    @Override
    public void update(Order order) {
        System.out.println("\n  ===== EMAIL NOTIFICATION =====");
        String message = buildMessage(order);
        sendEmail(recipientEmail, order.getOrderId(), message);
        System.out.println("  ==============================");
    }

    /**
     * Simulates sending an email to the recipient.
     * @param to      Recipient email address
     * @param orderId Order reference number
     * @param message Email body content
     */
    public void sendEmail(String to, String orderId, String message) {
        System.out.println("  To      : " + to);
        System.out.println("  Subject : FEC Order Update — Order #"
                + orderId);
        System.out.println("  Message : " + message);
    }

    /**
     * Builds the email message body based on order status.
     * @param order The updated order
     * @return Formatted message string
     */
    private String buildMessage(Order order) {
        return "Dear " + recipientName + ", your order #"
                + order.getOrderId()
                + " status has been updated to: "
                + order.getStatus()
                + ". Total: $" + order.getTotalAmount() + ".";
    }

    // Getters
    public String getRecipientEmail() { return recipientEmail; }
    public String getRecipientName()  { return recipientName; }
}