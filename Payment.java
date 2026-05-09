package model;

/**
 * Payment - represents a payment transaction for an order.
 * Supports FR7 - Payment Processing.
 */
public class Payment {

    private String paymentId;
    private String orderId;
    private double amount;
    private String paymentMethod;
    private boolean isSuccessful;

    // Constructor
    public Payment(String paymentId, String orderId,
                   double amount, String paymentMethod) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.isSuccessful = false;
    }

    // Mark payment as successful
    public void markSuccessful() {
        this.isSuccessful = true;
    }

    // Getters
    public String getPaymentId()    { return paymentId; }
    public String getOrderId()      { return orderId; }
    public double getAmount()       { return amount; }
    public String getPaymentMethod(){ return paymentMethod; }
    public boolean isSuccessful()   { return isSuccessful; }

    @Override
    public String toString() {
        return "Payment ID : " + paymentId + "\n" +
                "Order ID   : " + orderId + "\n" +
                "Amount     : $" + amount + "\n" +
                "Method     : " + paymentMethod + "\n" +
                "Status     : " + (isSuccessful ? "SUCCESS" : "PENDING");
    }
}