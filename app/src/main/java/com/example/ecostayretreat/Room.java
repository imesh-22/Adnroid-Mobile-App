package com.example.ecostayretreat;

import java.io.Serializable;

public class Room implements Serializable {

    private int id; // New field for the database ID
    private String name;
    private double price;
    private int availability;
    private String description;
    private String imageUri;

    public Room(int id, String name, double price, int availability, String description, String imageUri) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.availability = availability;
        this.description = description;
        this.imageUri = imageUri;
    }

    // Constructor for creating a new room before it has an ID
    public Room(String name, double price, int availability, String description, String imageUri) {
        this.name = name;
        this.price = price;
        this.availability = availability;
        this.description = description;
        this.imageUri = imageUri;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getAvailability() {
        return availability;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUri() {
        return imageUri;
    }
}