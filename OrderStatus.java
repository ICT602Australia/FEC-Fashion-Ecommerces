package model;

/**
 * OrderStatus - enum representing possible states of an order.
 * Supports FR8 - Order Tracking.
 */
public enum OrderStatus {
    PENDING,
    CONFIRMED,
    SHIPPED,
    DELIVERED,
    CANCELLED
}