package com.example.demo.model;

public class Profile {

    private String fullName;
    private String role;
    private String email;
    private String bio;

    public Profile(String fullName, String role, String email, String bio) {
        this.fullName = fullName;
        this.role = role;
        this.email = email;
        this.bio = bio;
    }

    public String getFullName() {
        return fullName;
    }

    public String getRole() {
        return role;
    }

    public String getEmail() {
        return email;
    }

    public String getBio() {
        return bio;
    }
}
