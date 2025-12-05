package com.example.ecostayretreat;

public class User {
    private int id; // New field for user ID
    private String username;
    private String email;
    private String profileImageUri;

    // New constructor with ID
    public User(int id, String username, String email, String profileImageUri) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.profileImageUri = profileImageUri;
    }

    // Existing constructor (can be kept if needed)
    public User(String username, String email, String profileImageUri) {
        this.username = username;
        this.email = email;
        this.profileImageUri = profileImageUri;
    }

    // New getter for ID
    public int getId() {
        return id;
    }

    // Existing getters...
    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getProfileImageUri() {
        return profileImageUri;
    }
}