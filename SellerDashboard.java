package model;

import java.util.ArrayList;
import java.util.List;

/**
 * SellerDashboard - provides business analytics for a seller.
 * Demonstrates realistic business logic as per assessment feedback.
 * Aggregated by Seller class.
 */
public class SellerDashboard {

    private String sellerId;
    private List<Product> products;
    private List<Order> orders;

    // Constructor
    public SellerDashboard(String sellerId,
                           List<Product> products,
                           List<Order> orders) {
        this.sellerId = sellerId;
        this.products = products;
        this.orders   = orders;
    }

    /**
     * Calculates total revenue from all confirmed orders.
     * @return Total sales amount
     */
    public double getTotalSales() {
        double total = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.CONFIRMED ||
                    order.getStatus() == OrderStatus.SHIPPED   ||
                    order.getStatus() == OrderStatus.DELIVERED) {
                total += order.getTotalAmount();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Returns products that are below the low stock threshold.
     * @return List of low stock products
     */
    public List<Product> getLowStockAlerts() {
        List<Product> lowStock = new ArrayList<>();
        for (Product product : products) {
            if (product.getInventory().isLowStock()) {
                lowStock.add(product);
            }
        }
        return lowStock;
    }

    /**
     * Returns total number of orders for this seller.
     * @return Order count
     */
    public int getOrderCount() {
        return orders.size();
    }

    /**
     * Returns top 3 products by price as featured products.
     * @return List of top products
     */
    public List<Product> getTopProducts() {
        List<Product> sorted = new ArrayList<>(products);
        sorted.sort((a, b) ->
                Double.compare(b.getPrice(), a.getPrice()));
        return sorted.size() > 3
                ? sorted.subList(0, 3)
                : sorted;
    }

    /**
     * Displays full dashboard summary.
     */
    public void displayDashboard() {
        System.out.println("\n  ======= SELLER DASHBOARD =======");
        System.out.println("  Seller ID     : " + sellerId);
        System.out.println("  Total Sales   : $" + getTotalSales());
        System.out.println("  Total Orders  : " + getOrderCount());

        System.out.println("\n  Top Products:");
        for (Product p : getTopProducts()) {
            System.out.println("    " + p.getName()
                    + " | $" + p.getPrice());
        }

        System.out.println("\n  Low Stock Alerts:");
        List<Product> low = getLowStockAlerts();
        if (low.isEmpty()) {
            System.out.println("    No low stock alerts.");
        } else {
            for (Product p : low) {
                System.out.println("    " + p.getName()
                        + " | Stock: "
                        + p.getInventory().getStockQuantity()
                        + " (LOW)");
            }
        }
        System.out.println("  =================================");
    }

    // Getters
    public String getSellerId() { return sellerId; }
}