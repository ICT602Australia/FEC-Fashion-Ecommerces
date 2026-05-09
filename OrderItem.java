package model;

/**
 * OrderItem - represents a single product line in an order.
 * Composition relationship with Order.
 */
public class OrderItem {

    private Product product;
    private int quantity;
    private double priceAtPurchase;

    // Constructor
    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        // Store price at time of purchase
        this.priceAtPurchase = product.getPrice();
    }

    // Calculate subtotal
    public double getSubtotal() {
        return priceAtPurchase * quantity;
    }

    // Getters
    public Product getProduct()       { return product; }
    public int getQuantity()          { return quantity; }
    public double getPriceAtPurchase(){ return priceAtPurchase; }

    @Override
    public String toString() {
        return product.getName() +
                " x" + quantity +
                " @ $" + priceAtPurchase +
                " = $" + getSubtotal();
    }
}