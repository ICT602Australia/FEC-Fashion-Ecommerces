package model;

import java.util.List;

/**
 * SalesReport - generates sales summary for sellers/admins.
 * Supports FR12 - Report Generation.
 */
public class SalesReport {

    private String reportId;
    private String sellerId;
    private List<Order> orders;

    // Constructor
    public SalesReport(String reportId, String sellerId, List<Order> orders) {
        this.reportId = reportId;
        this.sellerId = sellerId;
        this.orders = orders;
    }

    // Calculate total revenue
    public double getTotalRevenue() {
        return orders.stream()
                .mapToDouble(Order::getTotalAmount)
                .sum();
    }

    // Get total number of orders
    public int getTotalOrders() {
        return orders.size();
    }

    // Generate report summary
    public String generateSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("======= SALES REPORT =======\n");
        sb.append("Report ID     : ").append(reportId).append("\n");
        sb.append("Seller ID     : ").append(sellerId).append("\n");
        sb.append("Total Orders  : ").append(getTotalOrders()).append("\n");
        sb.append("Total Revenue : $").append(getTotalRevenue()).append("\n");
        sb.append("============================");
        return sb.toString();
    }

    // Getters
    public String getReportId()     { return reportId; }
    public String getSellerId()     { return sellerId; }
    public List<Order> getOrders()  { return orders; }
}