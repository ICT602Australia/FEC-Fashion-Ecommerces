package service;

import model.*;
import repository.DataStore;
import java.util.List;

/**
 * OrderService - handles order placement and tracking.
 * Supports FR6 - Order Placement, FR8 - Order Tracking,
 * FR12 - Report Generation.
 * Service layer of the Layered Architecture.
 */
public class OrderService {

    private DataStore dataStore;
    private PaymentService paymentService;

    // Constructor
    public OrderService(DataStore dataStore, PaymentService paymentService) {
        this.dataStore = dataStore;
        this.paymentService = paymentService;
    }

    /**
     * Places an order from customer's cart.
     * @param customer        The customer placing the order
     * @param shippingAddress Delivery address
     * @param paymentMethod   Payment method
     * @return Order object if successful, null otherwise
     */
    public Order placeOrder(Customer customer,
                            String shippingAddress,
                            String paymentMethod) {

        ShoppingCart cart = customer.getCart();

        // Check if cart is empty
        if (cart.isEmpty()) {
            System.out.println("  [ERROR] Your cart is empty.");
            return null;
        }

        // Validate stock for all items
        for (CartItem item : cart.getItems()) {
            Inventory inv = item.getProduct().getInventory();
            if (!inv.isAvailable() ||
                    inv.getStockQuantity() < item.getQuantity()) {
                System.out.println("  [ERROR] Insufficient stock for: "
                        + item.getProduct().getName());
                return null;
            }
        }

        // Generate order ID
        String orderId = dataStore.generateOrderId();

        // Create order
        Order order = new Order(orderId, customer.getUserId(),
                cart.getItems(), shippingAddress);

        // Process payment
        Payment payment = paymentService.processPayment(order, paymentMethod);
        if (payment == null) {
            return null;
        }

        // Reduce stock for each item
        for (CartItem item : cart.getItems()) {
            item.getProduct().getInventory()
                    .reduceStock(item.getQuantity());
        }

        // Save order and clear cart
        dataStore.addOrder(order);
        cart.clearCart();

        System.out.println("\n  ===== ORDER PLACED =====");
        System.out.println("  " + order);

        return order;
    }

    /**
     * Tracks order status by order ID.
     * @param orderId Order ID to track
     */
    public void trackOrder(String orderId) {
        Order order = dataStore.findOrderById(orderId);
        if (order == null) {
            System.out.println("  [ERROR] Order not found: " + orderId);
            return;
        }
        System.out.println("\n  ===== ORDER TRACKING =====");
        System.out.println("  Order ID : " + order.getOrderId());
        System.out.println("  Status   : " + order.getStatus());
        System.out.println("  Total    : $" + order.getTotalAmount());
        System.out.println("  Address  : " + order.getShippingAddress());
    }

    /**
     * Displays all orders for a customer.
     * @param customerId Customer ID
     */
    public void viewCustomerOrders(String customerId) {
        List<Order> orders = dataStore.getOrdersByCustomer(customerId);
        if (orders.isEmpty()) {
            System.out.println("  No orders found.");
            return;
        }
        System.out.println("\n  ===== YOUR ORDERS =====");
        for (Order order : orders) {
            System.out.println("  " + order);
            System.out.println("  ------------------------");
        }
    }

    /**
     * Generates a sales report for a seller.
     * @param sellerId Seller ID
     */
    public void generateSalesReport(String sellerId) {
        List<Order> allOrders = dataStore.getAllOrders();
        SalesReport report = new SalesReport(
                "RPT001", sellerId, allOrders);
        System.out.println("\n  " + report.generateSummary());
    }

    /**
     * Updates order status (used by admin).
     * @param orderId   Order ID
     * @param newStatus New status to set
     */
    public void updateOrderStatus(String orderId, OrderStatus newStatus) {
        Order order = dataStore.findOrderById(orderId);
        if (order == null) {
            System.out.println("  [ERROR] Order not found.");
            return;
        }
        order.updateStatus(newStatus);
        System.out.println("  [SUCCESS] Order " + orderId
                + " updated to: " + newStatus);
    }
}