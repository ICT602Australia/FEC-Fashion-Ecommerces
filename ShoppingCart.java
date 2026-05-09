package model;

import java.util.ArrayList;
import java.util.List;

/**
 * ShoppingCart - holds items selected by a customer.
 * Supports FR5 - Shopping Cart Management.
 * Composition relationship with CartItem.
 */
public class ShoppingCart {

    private String customerId;
    private List<CartItem> items;

    // Constructor
    public ShoppingCart(String customerId) {
        this.customerId = customerId;
        this.items = new ArrayList<>();
    }

    // Add product to cart
    public void addItem(Product product, int quantity) {
        // Check if product already exists in cart
        for (CartItem item : items) {
            if (item.getProduct().getProductId().equals(product.getProductId())) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        items.add(new CartItem(product, quantity));
    }

    // Remove item from cart
    public boolean removeItem(String productId) {
        return items.removeIf(item ->
                item.getProduct().getProductId().equals(productId));
    }

    // Calculate total price
    public double getTotalPrice() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    // Clear cart after order placed
    public void clearCart() {
        items.clear();
    }

    // Getters
    public String getCustomerId()   { return customerId; }
    public List<CartItem> getItems() { return items; }

    // Check if cart is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }

    @Override
    public String toString() {
        if (items.isEmpty()) return "Cart is empty.";
        StringBuilder sb = new StringBuilder();
        for (CartItem item : items) {
            sb.append("  ").append(item).append("\n");
        }
        sb.append("  Total: $").append(getTotalPrice());
        return sb.toString();
    }
}