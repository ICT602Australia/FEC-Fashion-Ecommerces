package model;

/**
 * CartItem - represents a single product entry in the shopping cart.
 * Supports FR5 - Shopping Cart Management.
 */
public class CartItem {

    private Product product;
    private int quantity;

    // Constructor
    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    // Calculate subtotal for this item
    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    // Getters
    public Product getProduct()  { return product; }
    public int getQuantity()     { return quantity; }

    // Update quantity
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return product.getName() +
                " x" + quantity +
                " = $" + getSubtotal();
    }
}