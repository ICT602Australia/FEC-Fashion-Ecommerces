package service;

/**
 * DebitCardPayment - concrete implementation of PaymentGateway.
 * Part of the Strategy Pattern for payment processing.
 * Applies LSP - substitutable for PaymentGateway interface.
 * Satisfies FR7 - Payment Processing.
 */
public class DebitCardPayment implements PaymentGateway {

    private String cardNumber;
    private String accountHolder;
    private String bankName;

    // Constructor
    public DebitCardPayment(String cardNumber,
                            String accountHolder,
                            String bankName) {
        this.cardNumber     = cardNumber;
        this.accountHolder  = accountHolder;
        this.bankName       = bankName;
    }

    /**
     * Validates debit card details before processing.
     * @return true if card details are valid
     */
    @Override
    public boolean validatePayment() {
        return cardNumber != null
                && cardNumber.length() == 16
                && accountHolder != null
                && !accountHolder.isEmpty()
                && bankName != null
                && !bankName.isEmpty();
    }

    /**
     * Processes the debit card payment.
     * @param amount Amount to charge
     * @return true if payment successful
     */
    @Override
    public boolean processPayment(double amount) {
        if (!validatePayment()) {
            System.out.println("  [ERROR] Invalid debit card details.");
            return false;
        }
        if (amount <= 0) {
            System.out.println("  [ERROR] Invalid payment amount.");
            return false;
        }
        // Simulate gateway processing
        System.out.println("  Processing Debit Card payment...");
        System.out.println("  Account Holder : " + accountHolder);
        System.out.println("  Bank           : " + bankName);
        System.out.println("  Amount         : $" + amount);
        return true;
    }

    /**
     * Returns the payment method name.
     * @return Method name string
     */
    @Override
    public String getMethodName() {
        return "Debit Card";
    }
}