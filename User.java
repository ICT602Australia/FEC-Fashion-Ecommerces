package model;

/**
 * Abstract base class representing a system user.
 * Demonstrates abstraction and inheritance (SOLID - OCP).
 */
public abstract class User {
    // User attributes
    private String userId;
    private String name;
    private String email;
    private String password;

    // Constructor
    public User(String userId, String name, String email, String password) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Abstract method - overridden by each subclass (Polymorphism)
    public abstract String getUserType();

    // Getters
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    @Override
    public String toString() {
        return getUserType() + " | " + name + " | " + email;
    }
}