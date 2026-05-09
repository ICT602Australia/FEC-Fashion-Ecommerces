package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Seller - extends User.
 * Represents a product seller in the FEC platform.
 */
public class Seller extends User {

    // List of products managed by this seller
    private List<Product> products;

    // Constructor
    public Seller(String userId, String name, String email, String password) {
        super(userId, name, email, password);
        this.products = new ArrayList<>();
    }

    // Polymorphism - overrides abstract method from User
    @Override
    public String getUserType() {
        return "Seller";
    }

    // Add product to seller's list
    public void addProduct(Product product) {
        products.add(product);
    }

    // Get all products by this seller
    public List<Product> getProducts() {
        return products;
    }
}