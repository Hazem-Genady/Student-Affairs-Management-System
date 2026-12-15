package sams;

import java.io.Serializable;

public abstract class User implements Serializable {

    private String id;
    private String name;
    private String email;
    private String password;
    private String role;

    //---------------------Constructor---------------------//
    public User(String id, String name, String email, String password, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    //---------------------Methods---------------------//
    public boolean login(String email, String password) {
        if (email == null || password == null) {
            return false;
        }
        return this.email.equalsIgnoreCase(email.trim()) && this.password.equals(password);
    }

    public void logout() {
        System.out.println("You logged out.\nSession end.");
    }

    public void updateProfile(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public boolean hasPermission(String feature) {
        return this.role != null && feature != null && this.role.equalsIgnoreCase(feature.trim());
    }

    //---------------------Getters & Setters---------------------//
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }

    @Override
    public String toString() {
        return this.id + " - " + this.name;
    }

    public abstract String getFullDetails();
}
