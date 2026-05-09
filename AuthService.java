package service;

import model.*;
import repository.DataStore;

/**
 * AuthService - handles user registration and login.
 * Supports FR1 - User Registration, FR2 - User Login.
 * Service layer of the Layered Architecture.
 */
public class AuthService {

    private DataStore dataStore;

    // Constructor
    public AuthService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    /**
     * Registers a new customer account.
     * @param name     Full name
     * @param email    Email address
     * @param password Password
     * @return true if registration successful
     */
    public boolean registerCustomer(String name, String email, String password) {
        // Check if email already exists
        if (dataStore.emailExists(email)) {
            System.out.println("  [ERROR] Email already registered.");
            return false;
        }

        // Validate inputs
        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            System.out.println("  [ERROR] All fields are required.");
            return false;
        }

        // Create and save new customer
        String userId = dataStore.generateUserId();
        Customer newCustomer = new Customer(userId, name, email, password);
        dataStore.addUser(newCustomer);

        System.out.println("  [SUCCESS] Account created! Your ID: " + userId);
        return true;
    }

    /**
     * Logs in a user by email and password.
     * @param email    Email address
     * @param password Password
     * @return User object if login successful, null otherwise
     */
    public User login(String email, String password) {
        User user = dataStore.findUserByEmail(email);

        // Validate credentials
        if (user == null || !user.getPassword().equals(password)) {
            System.out.println("  [ERROR] Invalid email or password.");
            return null;
        }

        System.out.println("  [SUCCESS] Welcome, " + user.getName()
                + "! Logged in as " + user.getUserType());
        return user;
    }
}