package model;

/**
 * Administrator - extends User.
 * Manages user accounts and monitors system operations.
 */
public class Administrator extends User {

    // Admin role/department
    private String role;

    // Constructor
    public Administrator(String userId, String name, String email, String password, String role) {
        super(userId, name, email, password);
        this.role = role;
    }

    // Polymorphism - overrides abstract method from User
    @Override
    public String getUserType() {
        return "Administrator";
    }

    // Get admin role
    public String getRole() {
        return role;
    }
}