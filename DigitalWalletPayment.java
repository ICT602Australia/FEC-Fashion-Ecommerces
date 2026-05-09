package service;

/**
 * DigitalWalletPayment - concrete implementation of PaymentGateway.
 * Part of the Strategy Pattern for payment processing.
 * Applies LSP - substitutable for PaymentGateway interface.
 * Satisfies FR7 - Payment Processing.
 */
public class DigitalWalletPayment implements PaymentGateway {

    private String walletId;
    private String walletProvider;
    private double walletBalance;

    // Constructor
    public DigitalWalletPayment(String walletId,
                                String walletProvider,
                                double walletBalance) {
        this.walletId       = walletId;
        this.walletProvider = walletProvider;
        this.walletBalance  = walletBalance;
    }

    /**
     * Validates digital wallet details before processing.
     * @return true if wallet details are valid
     */
    @Override
    public boolean validatePayment() {
        return walletId != null
                && !walletId.isEmpty()
                && walletProvider != null
                && !walletProvider.isEmpty()
                && walletBalance > 0;
    }

    /**
     * Processes the digital wallet payment.
     * @param amount Amount to charge
     * @return true if payment successful
     */
    @Override
    public boolean processPayment(double amount) {
        if (!validatePayment()) {
            System.out.println("  [ERROR] Invalid wallet details.");
            return false;
        }
        if (amount <= 0) {
            System.out.println("  [ERROR] Invalid payment amount.");
            return false;
        }
        if (walletBalance < amount) {
            System.out.println("  [ERROR] Insufficient wallet balance.");
            System.out.println("  Balance : $" + walletBalance);
            System.out.println("  Required: $" + amount);
            return false;
        }
        // Deduct from wallet balance
        walletBalance -= amount;
        System.out.println("  Processing Digital Wallet payment...");
        System.out.println("  Provider        : " + walletProvider);
        System.out.println("  Amount Charged  : $" + amount);
        System.out.println("  Remaining Balance: $"
                + Math.round(walletBalance * 100.0) / 100.0);
        return true;
    }

    /**
     * Returns the payment method name.
     * @return Method name string
     */
    @Override
    public String getMethodName() {
        return "Digital Wallet";
    }

    // Getter
    public double getWalletBalance() { return walletBalance; }
}