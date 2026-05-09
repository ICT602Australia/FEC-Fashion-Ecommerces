package service;

import model.Order;

/**
 * OrderObserver - interface for the Observer Pattern.
 * Defines the contract for all notification implementations.
 * Decouples notification logic from order processing logic.
 * Applies OCP - new notification types can be added without
 * modifying the Order class.
 * Satisfies FR8 - Order Tracking notifications.
 */
public interface OrderObserver {

    /**
     * Called when an order status changes.
     * @param order The order that was updated
     */
    void update(Order order);
}