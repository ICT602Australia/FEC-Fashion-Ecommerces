import model.*;
import repository.DataStore;
import service.*;
import java.util.Scanner;

/**
 * Main - Entry point for FEC Fashion E-Commerce Platform.
 * Presentation layer of the Layered Architecture.
 * CLI-based interface for all user interactions.
 * Uses Singleton DataStore throughout.
 */
public class Main {

    // Singleton DataStore instance
    static DataStore dataStore           = DataStore.getInstance();
    static AuthService authService       = new AuthService(dataStore);
    static ProductService productService = new ProductService(dataStore);
    static CartService cartService       = new CartService(dataStore);
    static PaymentService paymentService = new PaymentService(dataStore);
    static OrderService orderService     = new OrderService(dataStore, paymentService);
    static Scanner scanner               = new Scanner(System.in);

    // Currently logged in user
    static User loggedInUser = null;

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   Welcome to FEC - Fashion E-Commerce   ");
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            if (loggedInUser == null) {
                running = showMainMenu();
            } else {
                running = showUserMenu();
            }
        }
        System.out.println("\n  Thank you for using FEC. Goodbye!");
        scanner.close();
    }

    // ── Main Menu ─────────────────────────────────────────────────
    private static boolean showMainMenu() {
        System.out.println("\n------------------------------------------");
        System.out.println("  1. Login");
        System.out.println("  2. Register");
        System.out.println("  3. Browse Products");
        System.out.println("  0. Exit");
        System.out.println("------------------------------------------");
        System.out.print("  Enter choice: ");

        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1": handleLogin();          break;
            case "2": handleRegister();       break;
            case "3": handleBrowseProducts(); break;
            case "0": return false;
            default:  System.out.println("  [ERROR] Invalid choice.");
        }
        return true;
    }

    // ── User Menu ─────────────────────────────────────────────────
    private static boolean showUserMenu() {
        System.out.println("\n------------------------------------------");
        System.out.println("  Logged in as: " + loggedInUser.getName()
                + " [" + loggedInUser.getUserType() + "]");
        System.out.println("------------------------------------------");

        switch (loggedInUser.getUserType()) {
            case "Customer":      showCustomerMenu(); break;
            case "Seller":        showSellerMenu();   break;
            case "Administrator": showAdminMenu();    break;
        }
        return true;
    }

    // ── Customer Menu ─────────────────────────────────────────────
    private static void showCustomerMenu() {
        System.out.println("  1. Browse All Products");
        System.out.println("  2. Search Products");
        System.out.println("  3. Browse by Category");
        System.out.println("  4. Add to Cart");
        System.out.println("  5. View Cart");
        System.out.println("  6. Remove from Cart");
        System.out.println("  7. Apply Discount Code");
        System.out.println("  8. Place Order");
        System.out.println("  9. Track Order");
        System.out.println("  10. View My Orders");
        System.out.println("  0. Logout");
        System.out.print("  Enter choice: ");

        Customer customer = (Customer) loggedInUser;
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                productService.browseAllProducts();
                break;
            case "2":
                System.out.print("  Enter keyword: ");
                productService.searchProducts(
                        scanner.nextLine().trim());
                break;
            case "3":
                System.out.println(
                        "  Categories: Clothing, Footwear, Accessories");
                System.out.print("  Enter category: ");
                productService.browseByCategory(
                        scanner.nextLine().trim());
                break;
            case "4":
                System.out.print("  Enter Product ID: ");
                String pid = scanner.nextLine().trim();
                System.out.print("  Enter quantity: ");
                int qty = Integer.parseInt(
                        scanner.nextLine().trim());
                cartService.addToCart(customer, pid, qty);
                break;
            case "5":
                cartService.viewCart(customer);
                break;
            case "6":
                System.out.print("  Enter Product ID to remove: ");
                cartService.removeFromCart(
                        customer, scanner.nextLine().trim());
                break;
            case "7":
                // Apply discount code
                System.out.print("  Enter discount code: ");
                String code = scanner.nextLine().trim();
                Discount discount = dataStore.findDiscountByCode(code);
                if (discount == null || !discount.isValid()) {
                    System.out.println(
                            "  [ERROR] Invalid or expired discount code.");
                } else {
                    double original =
                            customer.getCart().getTotalPrice();
                    double discounted =
                            discount.applyDiscount(original);
                    System.out.println(
                            "  [SUCCESS] Discount applied!");
                    System.out.println(
                            "  Original  : $" + original);
                    System.out.println(
                            "  Discounted: $" + discounted);
                    System.out.println(
                            "  Saving    : $" +
                                    Math.round((original - discounted)
                                            * 100.0) / 100.0);
                }
                break;
            case "8":
                System.out.print("  Enter shipping address: ");
                String address = scanner.nextLine().trim();
                System.out.println(
                        "  Payment: Credit Card, Debit Card, Digital Wallet");
                System.out.print("  Enter payment method: ");
                String method = scanner.nextLine().trim();

                // Register email notification observer
                Order placedOrder = orderService.placeOrder(
                        customer, address, method);
                if (placedOrder != null) {
                    EmailNotification notification =
                            new EmailNotification(
                                    customer.getEmail(),
                                    customer.getName()
                            );
                    placedOrder.addObserver(notification);
                }
                break;
            case "9":
                System.out.print("  Enter Order ID: ");
                orderService.trackOrder(scanner.nextLine().trim());
                break;
            case "10":
                orderService.viewCustomerOrders(
                        customer.getUserId());
                break;
            case "0":
                loggedInUser = null;
                System.out.println("  [SUCCESS] Logged out.");
                break;
            default:
                System.out.println("  [ERROR] Invalid choice.");
        }
    }

    // ── Seller Menu ───────────────────────────────────────────────
    private static void showSellerMenu() {
        System.out.println("  1. View My Products");
        System.out.println("  2. Add New Product");
        System.out.println("  3. View Sales Report");
        System.out.println("  4. View Seller Dashboard");
        System.out.println("  5. View Active Discounts");
        System.out.println("  0. Logout");
        System.out.print("  Enter choice: ");

        Seller seller = (Seller) loggedInUser;
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                System.out.println("\n  ===== MY PRODUCTS =====");
                for (Product p : seller.getProducts()) {
                    System.out.println("  " + p);
                }
                break;
            case "2":
                System.out.print("  Product ID   : ");
                String id = scanner.nextLine().trim();
                System.out.print("  Name         : ");
                String name = scanner.nextLine().trim();
                System.out.print("  Description  : ");
                String desc = scanner.nextLine().trim();
                System.out.print("  Price        : ");
                double price = Double.parseDouble(
                        scanner.nextLine().trim());
                System.out.println(
                        "  Categories: Clothing, Footwear, Accessories");
                System.out.print("  Category     : ");
                String catName = scanner.nextLine().trim();
                System.out.print("  Stock Qty    : ");
                int stock = Integer.parseInt(
                        scanner.nextLine().trim());
                Category cat = new Category("C00X", catName);
                productService.addProduct(
                        seller, id, name, desc, price, cat, stock);
                break;
            case "3":
                orderService.generateSalesReport(
                        seller.getUserId());
                break;
            case "4":
                // Show seller dashboard with analytics
                SellerDashboard dashboard = new SellerDashboard(
                        seller.getUserId(),
                        seller.getProducts(),
                        dataStore.getAllOrders()
                );
                dashboard.displayDashboard();
                break;
            case "5":
                System.out.println("\n  ===== ACTIVE DISCOUNTS =====");
                for (Discount d : dataStore.getAllDiscounts()) {
                    if (d.isValid()) {
                        System.out.println("  " + d);
                    }
                }
                break;
            case "0":
                loggedInUser = null;
                System.out.println("  [SUCCESS] Logged out.");
                break;
            default:
                System.out.println("  [ERROR] Invalid choice.");
        }
    }

    // ── Admin Menu ────────────────────────────────────────────────
    private static void showAdminMenu() {
        System.out.println("  1. View All Users");
        System.out.println("  2. View All Orders");
        System.out.println("  3. Update Order Status");
        System.out.println("  4. View Sales Report");
        System.out.println("  5. View All Discounts");
        System.out.println("  0. Logout");
        System.out.print("  Enter choice: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                System.out.println("\n  ===== ALL USERS =====");
                for (User u : dataStore.getAllUsers()) {
                    System.out.println("  " + u);
                }
                break;
            case "2":
                System.out.println("\n  ===== ALL ORDERS =====");
                if (dataStore.getAllOrders().isEmpty()) {
                    System.out.println("  No orders yet.");
                }
                for (Order o : dataStore.getAllOrders()) {
                    System.out.println("  " + o);
                    System.out.println("  ----------------------");
                }
                break;
            case "3":
                System.out.print("  Enter Order ID: ");
                String oid = scanner.nextLine().trim();
                System.out.println(
                        "  Statuses: PENDING, CONFIRMED, PROCESSING, " +
                                "SHIPPED, DELIVERED, CANCELLED, REFUNDED");
                System.out.print("  Enter new status: ");
                String statusStr = scanner.nextLine().trim();
                try {
                    OrderStatus status = OrderStatus.valueOf(
                            statusStr.toUpperCase());
                    orderService.updateOrderStatus(oid, status);
                } catch (IllegalArgumentException e) {
                    System.out.println("  [ERROR] Invalid status.");
                }
                break;
            case "4":
                orderService.generateSalesReport("ALL");
                break;
            case "5":
                System.out.println("\n  ===== ALL DISCOUNTS =====");
                for (Discount d : dataStore.getAllDiscounts()) {
                    System.out.println("  " + d);
                }
                break;
            case "0":
                loggedInUser = null;
                System.out.println("  [SUCCESS] Logged out.");
                break;
            default:
                System.out.println("  [ERROR] Invalid choice.");
        }
    }

    // ── Auth Handlers ─────────────────────────────────────────────
    private static void handleLogin() {
        System.out.println("\n  ===== LOGIN =====");
        System.out.print("  Email    : ");
        String email = scanner.nextLine().trim();
        System.out.print("  Password : ");
        String password = scanner.nextLine().trim();
        loggedInUser = authService.login(email, password);
    }

    private static void handleRegister() {
        System.out.println("\n  ===== REGISTER =====");
        System.out.print("  Full Name : ");
        String name = scanner.nextLine().trim();
        System.out.print("  Email     : ");
        String email = scanner.nextLine().trim();
        System.out.print("  Password  : ");
        String password = scanner.nextLine().trim();
        authService.registerCustomer(name, email, password);
    }

    private static void handleBrowseProducts() {
        productService.browseAllProducts();
    }
}