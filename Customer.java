package model;

/**
 * Customer - extends User.
 * Represents a shopping customer in the FEC platform.
 */
public class Customer extends User {

    // Customer's shopping cart
    private ShoppingCart cart;

    // Constructor
    public Customer(String userId, String name, String email, String password) {
        super(userId, name, email, password);
        this.cart = new ShoppingCart(userId);
    }

    // Polymorphism - overrides abstract method from User
    @Override
    public String getUserType() {
        return "Customer";
    }

    // Get this customer's shopping cart
    public ShoppingCart getCart() {
        return cart;
    }
}