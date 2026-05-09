package model;

/**
 * Discount - represents a promotional coupon in the FEC platform.
 * Supports realistic business logic for price reductions.
 * Satisfies FR5 - Shopping Cart Management.
 */
public class Discount {

    private String code;
    private double percentage;
    private boolean isActive;
    private String expiryDate;

    // Constructor
    public Discount(String code, double percentage,
                    boolean isActive, String expiryDate) {
        this.code       = code;
        this.percentage = percentage;
        this.isActive   = isActive;
        this.expiryDate = expiryDate;
    }

    /**
     * Validates whether this discount is usable.
     * @return true if discount is active
     */
    public boolean isValid() {
        return isActive && percentage > 0 && percentage <= 100;
    }

    /**
     * Applies discount percentage to a given amount.
     * @param amount Original price
     * @return Discounted price
     */
    public double applyDiscount(double amount) {
        if (!isValid()) return amount;
        double saving = amount * (percentage / 100);
        return Math.round((amount - saving) * 100.0) / 100.0;
    }

    // Getters
    public String getCode()        { return code; }
    public double getPercentage()  { return percentage; }
    public boolean isActive()      { return isActive; }
    public String getExpiryDate()  { return expiryDate; }

    @Override
    public String toString() {
        return "Code: " + code +
                " | " + percentage + "% off" +
                " | Active: " + isActive;
    }
}