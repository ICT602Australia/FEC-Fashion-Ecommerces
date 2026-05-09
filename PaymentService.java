package service;

import model.*;
import repository.DataStore;

/**
 * PaymentService - handles payment processing using Strategy Pattern.
 * Uses PaymentGateway interface to support multiple payment methods.
 * Applies OCP - new payment methods can be added without modification.
 * Applies DIP - depends on PaymentGateway abstraction, not concretions.
 * Satisfies FR7 - Payment Processing.
 */
public class PaymentService {

    private DataStore dataStore;

    // Constructor
    public PaymentService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    /**
     * Processes payment for an order using the Strategy Pattern.
     * Selects the correct PaymentGateway implementation based
     * on the payment method chosen by the customer.
     * @param order         The order to pay for
     * @param paymentMethod Payment method string
     * @return Payment object if successful, null otherwise
     */
    public Payment processPayment(Order order, String paymentMethod) {

        // Select payment strategy based on method chosen
        PaymentGateway gateway = selectGateway(paymentMethod);

        if (gateway == null) {
            System.out.println("  [ERROR] Invalid payment method.");
            System.out.println("  Accepted: Credit Card, " +
                    "Debit Card, Digital Wallet");
            return null;
        }

        // Validate payment details
        if (!gateway.validatePayment()) {
            System.out.println("  [ERROR] Payment validation failed.");
            return null;
        }

        // Process payment through selected gateway
        System.out.println("  Processing payment via "
                + gateway.getMethodName() + "...");
        boolean success = gateway.processPayment(
                order.getTotalAmount());

        if (!success) {
            System.out.println("  [ERROR] Payment failed.");
            return null;
        }

        // Create payment record
        String paymentId = dataStore.generatePaymentId();
        Payment payment  = new Payment(
                paymentId,
                order.getOrderId(),
                order.getTotalAmount(),
                gateway.getMethodName()
        );

        payment.markSuccessful();
        order.updateStatus(OrderStatus.CONFIRMED);
        dataStore.addPayment(payment);

        System.out.println("  [SUCCESS] Payment confirmed!");
        System.out.println("  Payment ID : " + paymentId);
        System.out.println("  Method     : " + gateway.getMethodName());
        System.out.println("  Amount     : $" + order.getTotalAmount());

        return payment;
    }

    /**
     * Selects the appropriate PaymentGateway implementation
     * based on the payment method string.
     * This is the core of the Strategy Pattern selection.
     * @param method Payment method name
     * @return Correct PaymentGateway implementation
     */
    private PaymentGateway selectGateway(String method) {
        if (method == null) return null;

        switch (method.toLowerCase().trim()) {
            case "credit card":
                // Default demo credit card credentials
                return new CreditCardPayment(
                        "1234567890123456",
                        "Demo Customer",
                        "12/26"
                );
            case "debit card":
                // Default demo debit card credentials
                return new DebitCardPayment(
                        "9876543210987654",
                        "Demo Customer",
                        "Commonwealth Bank"
                );
            case "digital wallet":
                // Default demo wallet with sufficient balance
                return new DigitalWalletPayment(
                        "WALLET001",
                        "PayPal",
                        9999.99
                );
            default:
                return null;
        }
    }
}