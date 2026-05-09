package service;

/**
 * PaymentGateway - interface for the Strategy Pattern.
 * Defines the contract for all payment method implementations.
 * Applies OCP (Open-Closed Principle) - open for extension,
 * closed for modification.
 * Satisfies FR7 - Payment Processing.
 */
public interface PaymentGateway {

    /**
     * Processes a payment for the given amount.
     * @param amount The total amount to charge
     * @return true if payment was successful
     */
    boolean processPayment(double amount);

    /**
     * Validates payment details before processing.
     * @return true if payment details are valid
     */
    boolean validatePayment();

    /**
     * Returns the name of the payment method.
     * @return Payment method name
     */
    String getMethodName();
}