package model;

/**
 * Inventory - tracks stock levels for a product.
 * Supports FR10 - Inventory Management.
 * Includes low stock threshold for realistic business logic.
 * Composition relationship with Product.
 */
public class Inventory {

    private String productId;
    private int stockQuantity;
    private int lowStockThreshold;

    // Constructor
    public Inventory(String productId, int stockQuantity) {
        this.productId         = productId;
        this.stockQuantity     = stockQuantity;
        this.lowStockThreshold = 10; // default threshold
    }

    // Constructor with custom threshold
    public Inventory(String productId, int stockQuantity,
                     int lowStockThreshold) {
        this.productId         = productId;
        this.stockQuantity     = stockQuantity;
        this.lowStockThreshold = lowStockThreshold;
    }

    /**
     * Checks if product is available in stock.
     * @return true if stock is greater than zero
     */
    public boolean isAvailable() {
        return stockQuantity > 0;
    }

    /**
     * Checks if stock has fallen below the low stock threshold.
     * Used by SellerDashboard for low stock alerts.
     * @return true if stock is below threshold
     */
    public boolean isLowStock() {
        return stockQuantity <= lowStockThreshold;
    }

    /**
     * Reduces stock by the ordered quantity.
     * @param quantity Quantity to reduce
     * @return true if reduction was successful
     */
    public boolean reduceStock(int quantity) {
        if (stockQuantity >= quantity) {
            stockQuantity -= quantity;
            // Alert if stock drops below threshold
            if (isLowStock()) {
                System.out.println("  [ALERT] Low stock warning for "
                        + "product: " + productId
                        + " | Remaining: " + stockQuantity);
            }
            return true;
        }
        System.out.println("  [ERROR] Insufficient stock.");
        return false;
    }

    /**
     * Increases stock by the given quantity.
     * @param quantity Quantity to add
     */
    public void addStock(int quantity) {
        stockQuantity += quantity;
        System.out.println("  [SUCCESS] Stock updated. "
                + "New quantity: " + stockQuantity);
    }

    /**
     * Updates the low stock threshold.
     * @param threshold New threshold value
     */
    public void setLowStockThreshold(int threshold) {
        this.lowStockThreshold = threshold;
    }

    // Getters
    public String getProductId()       { return productId; }
    public int getStockQuantity()      { return stockQuantity; }
    public int getLowStockThreshold()  { return lowStockThreshold; }
}