package repository;

import model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DataStore - Singleton pattern implementation.
 * Acts as the in-memory repository for all system data.
 * Ensures only one instance exists throughout the application.
 * Repository layer of the Layered Architecture.
 */
public class DataStore {

    // Singleton instance
    private static DataStore instance;

    // In-memory storage
    private List<User> users;
    private List<Product> products;
    private List<Order> orders;
    private List<Payment> payments;
    private List<Discount> discounts;

    // ── Singleton Pattern ─────────────────────────────────────────

    /**
     * Private constructor prevents direct instantiation.
     * Enforces Singleton pattern.
     */
    private DataStore() {
        users     = new ArrayList<>();
        products  = new ArrayList<>();
        orders    = new ArrayList<>();
        payments  = new ArrayList<>();
        discounts = new ArrayList<>();
        loadSampleData();
    }

    /**
     * Returns the single instance of DataStore.
     * Creates it if it does not yet exist.
     * @return Singleton DataStore instance
     */
    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    // ── Sample Data ───────────────────────────────────────────────

    /**
     * Preloads sample data into the in-memory store.
     */
    private void loadSampleData() {

        // Categories
        Category clothing    = new Category("C001", "Clothing");
        Category footwear    = new Category("C002", "Footwear");
        Category accessories = new Category("C003", "Accessories");

        // Seller
        Seller seller = new Seller(
                "S001", "John Store", "john@fec.com", "seller123");

        // Products with low stock threshold of 10
        Product p1 = new Product("P001", "Casual T-Shirt",
                "Comfortable cotton t-shirt",
                29.99, clothing, "S001", 50);
        Product p2 = new Product("P002", "Running Shoes",
                "Lightweight sports shoes",
                89.99, footwear, "S001", 30);
        Product p3 = new Product("P003", "Leather Belt",
                "Genuine leather belt",
                19.99, accessories, "S001", 8);
        Product p4 = new Product("P004", "Denim Jacket",
                "Classic blue denim jacket",
                59.99, clothing, "S001", 5);
        Product p5 = new Product("P005", "Sneakers",
                "Trendy white sneakers",
                74.99, footwear, "S001", 40);

        seller.addProduct(p1);
        seller.addProduct(p2);
        seller.addProduct(p3);
        seller.addProduct(p4);
        seller.addProduct(p5);

        // Customer
        Customer customer = new Customer(
                "U001", "Alice Smith", "alice@gmail.com", "alice123");

        // Administrator
        Administrator admin = new Administrator(
                "A001", "Admin User", "admin@fec.com", "admin123",
                "System Admin");

        // Discounts
        Discount d1 = new Discount(
                "SAVE10", 10.0, true, "2025-12-31");
        Discount d2 = new Discount(
                "FASHION20", 20.0, true, "2025-06-30");
        Discount d3 = new Discount(
                "EXPIRED5", 5.0, false, "2024-01-01");

        // Save to store
        users.add(seller);
        users.add(customer);
        users.add(admin);
        products.add(p1);
        products.add(p2);
        products.add(p3);
        products.add(p4);
        products.add(p5);
        discounts.add(d1);
        discounts.add(d2);
        discounts.add(d3);
    }

    // ── User Operations ───────────────────────────────────────────

    /** Adds a new user to the store. */
    public void addUser(User user) {
        users.add(user);
    }

    /** Finds a user by email address. */
    public User findUserByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }

    /** Checks if an email address is already registered. */
    public boolean emailExists(String email) {
        return findUserByEmail(email) != null;
    }

    /** Returns all registered users. */
    public List<User> getAllUsers() { return users; }

    // ── Product Operations ────────────────────────────────────────

    /** Adds a new product to the store. */
    public void addProduct(Product product) {
        products.add(product);
    }

    /** Finds a product by its ID. */
    public Product findProductById(String productId) {
        for (Product product : products) {
            if (product.getProductId().equals(productId)) {
                return product;
            }
        }
        return null;
    }

    /** Returns all products. */
    public List<Product> getAllProducts() { return products; }

    /** Searches products by keyword. */
    public List<Product> searchProducts(String keyword) {
        List<Product> results = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().toLowerCase()
                    .contains(keyword.toLowerCase())) {
                results.add(product);
            }
        }
        return results;
    }

    /** Returns products filtered by category name. */
    public List<Product> getProductsByCategory(String categoryName) {
        List<Product> results = new ArrayList<>();
        for (Product product : products) {
            if (product.getCategory().getCategoryName()
                    .equalsIgnoreCase(categoryName)) {
                results.add(product);
            }
        }
        return results;
    }

    // ── Order Operations ──────────────────────────────────────────

    /** Saves a new order. */
    public void addOrder(Order order) {
        orders.add(order);
    }

    /** Finds an order by its ID. */
    public Order findOrderById(String orderId) {
        for (Order order : orders) {
            if (order.getOrderId().equals(orderId)) {
                return order;
            }
        }
        return null;
    }

    /** Returns all orders for a specific customer. */
    public List<Order> getOrdersByCustomer(String customerId) {
        List<Order> results = new ArrayList<>();
        for (Order order : orders) {
            if (order.getCustomerId().equals(customerId)) {
                results.add(order);
            }
        }
        return results;
    }

    /** Returns all orders. */
    public List<Order> getAllOrders() { return orders; }

    // ── Payment Operations ────────────────────────────────────────

    /** Saves a payment record. */
    public void addPayment(Payment payment) {
        payments.add(payment);
    }

    /** Returns all payments. */
    public List<Payment> getAllPayments() { return payments; }

    // ── Discount Operations ───────────────────────────────────────

    /** Finds a discount by coupon code. */
    public Discount findDiscountByCode(String code) {
        for (Discount discount : discounts) {
            if (discount.getCode().equalsIgnoreCase(code)) {
                return discount;
            }
        }
        return null;
    }

    /** Returns all discounts. */
    public List<Discount> getAllDiscounts() { return discounts; }

    // ── ID Generators ─────────────────────────────────────────────

    /** Generates a unique order ID. */
    public String generateOrderId() {
        return "ORD" + String.format("%03d", orders.size() + 1);
    }

    /** Generates a unique payment ID. */
    public String generatePaymentId() {
        return "PAY" + String.format("%03d", payments.size() + 1);
    }

    /** Generates a unique user ID. */
    public String generateUserId() {
        return "U" + String.format("%03d", users.size() + 1);
    }
}