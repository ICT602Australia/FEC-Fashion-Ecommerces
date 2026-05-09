package service;

/**
 * CreditCardPayment - concrete implementation of PaymentGateway.
 * Part of the Strategy Pattern for payment processing.
 * Applies LSP - substitutable for PaymentGateway interface.
 * Satisfies FR7 - Payment Processing.
 */
public class CreditCardPayment implements PaymentGateway {

    private String cardNumber;
    private String cardHolder;
    private String expiryDate;

    // Constructor
    public CreditCardPayment(String cardNumber,
                             String cardHolder,
                             String expiryDate) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
        this.expiryDate = expiryDate;
    }

    /**
     * Validates credit card details before processing.
     * @return true if card details are valid
     */
    @Override
    public boolean validatePayment() {
        // Validate card number length and holder name
        return cardNumber != null
                && cardNumber.length() == 16
                && cardHolder != null
                && !cardHolder.isEmpty()
                && expiryDate != null
                && !expiryDate.isEmpty();
    }

    /**
     * Processes the credit card payment.
     * @param amount Amount to charge
     * @return true if payment successful
     */
    @Override
    public boolean processPayment(double amount) {
        if (!validatePayment()) {
            System.out.println("  [ERROR] Invalid credit card details.");
            return false;
        }
        if (amount <= 0) {
            System.out.println("  [ERROR] Invalid payment amount.");
            return false;
        }
        // Simulate gateway processing
        System.out.println("  Processing Credit Card payment...");
        System.out.println("  Card Holder : " + cardHolder);
        System.out.println("  Amount      : $" + amount);
        return true;
    }

    /**
     * Returns the payment method name.
     * @return Method name string
     */
    @Override
    public String getMethodName() {
        return "Credit Card";
    }
}