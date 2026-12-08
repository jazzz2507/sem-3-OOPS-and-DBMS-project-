package com.simple;


public class User {

    // OOPs: Encapsulation - Private fields prevent unauthorized direct access or tampering
    private String username;
    private String password;
    private String role; // "admin" or "customer"

    // OOPs: Polymorphism (Constructor Overloading) - Default constructor
    public User() {
    }

    // OOPs: Polymorphism (Constructor Overloading) - Full parameterized constructor
    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // OOPs: Polymorphism (Constructor Overloading) - Constructor without password (safe for display/session)
    public User(String username, String role) {
        this.username = username;
        this.password = "";
        this.role = role;
    }

    // OOPs: Encapsulation - Public Getters and Setters provide controlled access
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // Helper method to check admin privileges
    public boolean isAdmin() {
        return "admin".equalsIgnoreCase(this.role);
    }

    // OOPs: Polymorphism (Method Overriding) - Custom string representation of the object
    @Override
    public String toString() {
        return "User [Username: " + username + ", Role: " + role + "]";
    }
}

