package service;

import model.*;
import repository.DataStore;
import java.util.List;

/**
 * ProductService - handles product browsing, search and management.
 * Supports FR3 - Product Browsing, FR4 - Product Search,
 * FR9 - Product Management.
 * Service layer of the Layered Architecture.
 */
public class ProductService {

    private DataStore dataStore;

    // Constructor
    public ProductService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    /**
     * Displays all available products.
     */
    public void browseAllProducts() {
        List<Product> products = dataStore.getAllProducts();
        if (products.isEmpty()) {
            System.out.println("  No products available.");
            return;
        }
        System.out.println("\n  ===== ALL PRODUCTS =====");
        for (Product p : products) {
            System.out.println("  " + p);
        }
    }

    /**
     * Searches products by keyword.
     * @param keyword Search term
     */
    public void searchProducts(String keyword) {
        List<Product> results = dataStore.searchProducts(keyword);
        if (results.isEmpty()) {
            System.out.println("  No products found for: " + keyword);
            return;
        }
        System.out.println("\n  ===== SEARCH RESULTS =====");
        for (Product p : results) {
            System.out.println("  " + p);
        }
    }

    /**
     * Displays products filtered by category.
     * @param categoryName Category to filter by
     */
    public void browseByCategory(String categoryName) {
        List<Product> results = dataStore.getProductsByCategory(categoryName);
        if (results.isEmpty()) {
            System.out.println("  No products found in: " + categoryName);
            return;
        }
        System.out.println("\n  ===== " + categoryName.toUpperCase() + " =====");
        for (Product p : results) {
            System.out.println("  " + p);
        }
    }

    /**
     * Adds a new product listing by seller.
     * @param seller        The seller adding the product
     * @param productId     Unique product ID
     * @param name          Product name
     * @param description   Product description
     * @param price         Product price
     * @param category      Product category
     * @param stockQuantity Initial stock quantity
     */
    public void addProduct(Seller seller, String productId, String name,
                           String description, double price,
                           Category category, int stockQuantity) {
        Product product = new Product(productId, name, description,
                price, category, seller.getUserId(), stockQuantity);
        dataStore.addProduct(product);
        seller.addProduct(product);
        System.out.println("  [SUCCESS] Product added: " + name);
    }

    /**
     * Retrieves a product by its ID.
     * @param productId Product ID
     * @return Product object or null
     */
    public Product getProductById(String productId) {
        Product product = dataStore.findProductById(productId);
        if (product == null) {
            System.out.println("  [ERROR] Product not found: " + productId);
        }
        return product;
    }
}