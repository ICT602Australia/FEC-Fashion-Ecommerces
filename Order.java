package model;

import service.OrderObserver;
import java.util.ArrayList;
import java.util.List;

/**
 * Order - represents a placed order by a customer.
 * Implements Observer Pattern - notifies observers on status change.
 * Supports FR6 - Order Placement, FR8 - Order Tracking.
 * Composition relationship with OrderItem.
 */
public class Order {

    private String orderId;
    private String customerId;
    private List<OrderItem> orderItems;
    private OrderStatus status;
    private double totalAmount;
    private double discountAmount;
    private String shippingAddress;

    // Observer Pattern - list of registered observers
    private List<OrderObserver> observers;

    // Constructor
    public Order(String orderId, String customerId,
                 List<CartItem> cartItems, String shippingAddress) {
        this.orderId         = orderId;
        this.customerId      = customerId;
        this.shippingAddress = shippingAddress;
        this.status          = OrderStatus.PENDING;
        this.discountAmount  = 0.0;
        this.orderItems      = new ArrayList<>();
        this.observers       = new ArrayList<>();

        // Convert cart items to order items
        for (CartItem cartItem : cartItems) {
            orderItems.add(new OrderItem(
                    cartItem.getProduct(),
                    cartItem.getQuantity()
            ));
        }

        // Calculate total
        this.totalAmount = orderItems.stream()
                .mapToDouble(OrderItem::getSubtotal)
                .sum();
        this.totalAmount = Math.round(totalAmount * 100.0) / 100.0;
    }

    // ── Observer Pattern ──────────────────────────────────────────

    /**
     * Registers an observer to receive order updates.
     * @param observer Observer to add
     */
    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    /**
     * Removes a registered observer.
     * @param observer Observer to remove
     */
    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    /**
     * Notifies all registered observers of a status change.
     * Implements the Observer Pattern notification mechanism.
     */
    public void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.update(this);
        }
    }

    // ── Business Logic ────────────────────────────────────────────

    /**
     * Updates the order status and notifies all observers.
     * @param newStatus New status to apply
     */
    public void updateStatus(OrderStatus newStatus) {
        this.status = newStatus;
        System.out.println("  Order " + orderId
                + " status updated to: " + newStatus);
        notifyObservers();
    }

    /**
     * Applies a discount amount to the order total.
     * @param discountAmount Amount to deduct
     */
    public void applyDiscount(double discountAmount) {
        this.discountAmount = discountAmount;
        this.totalAmount = Math.round(
                (totalAmount - discountAmount) * 100.0) / 100.0;
        System.out.println("  Discount applied: $" + discountAmount);
    }

    // ── Getters ───────────────────────────────────────────────────
    public String getOrderId()             { return orderId; }
    public String getCustomerId()          { return customerId; }
    public List<OrderItem> getOrderItems() { return orderItems; }
    public OrderStatus getStatus()         { return status; }
    public double getTotalAmount()         { return totalAmount; }
    public double getDiscountAmount()      { return discountAmount; }
    public String getShippingAddress()     { return shippingAddress; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order ID  : ").append(orderId).append("\n");
        sb.append("Status    : ").append(status).append("\n");
        sb.append("Address   : ").append(shippingAddress).append("\n");
        sb.append("Items     :\n");
        for (OrderItem item : orderItems) {
            sb.append("  ").append(item).append("\n");
        }
        if (discountAmount > 0) {
            sb.append("Discount  : -$").append(discountAmount).append("\n");
        }
        sb.append("Total     : $").append(totalAmount);
        return sb.toString();
    }
}