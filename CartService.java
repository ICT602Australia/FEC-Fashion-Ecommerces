package service;

import model.*;
import repository.DataStore;

/**
 * CartService - manages shopping cart operations.
 * Supports FR5 - Shopping Cart Management.
 * Service layer of the Layered Architecture.
 */
public class CartService {

    private DataStore dataStore;

    // Constructor
    public CartService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    /**
     * Adds a product to the customer's cart.
     * @param customer  The customer
     * @param productId Product to add
     * @param quantity  Quantity to add
     */
    public void addToCart(Customer customer, String productId, int quantity) {
        Product product = dataStore.findProductById(productId);

        if (product == null) {
            System.out.println("  [ERROR] Product not found.");
            return;
        }

        // Check stock availability
        if (!product.getInventory().isAvailable()) {
            System.out.println("  [ERROR] Product out of stock.");
            return;
        }

        customer.getCart().addItem(product, quantity);
        System.out.println("  [SUCCESS] Added to cart: " + product.getName());
    }

    /**
     * Removes a product from the customer's cart.
     * @param customer  The customer
     * @param productId Product to remove
     */
    public void removeFromCart(Customer customer, String productId) {
        boolean removed = customer.getCart().removeItem(productId);
        if (removed) {
            System.out.println("  [SUCCESS] Item removed from cart.");
        } else {
            System.out.println("  [ERROR] Item not found in cart.");
        }
    }

    /**
     * Displays all items in the customer's cart.
     * @param customer The customer
     */
    public void viewCart(Customer customer) {
        System.out.println("\n  ===== YOUR CART =====");
        System.out.println(customer.getCart().toString());
    }
}