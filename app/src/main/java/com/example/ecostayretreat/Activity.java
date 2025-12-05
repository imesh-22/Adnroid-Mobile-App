package com.example.ecostayretreat;

import java.io.Serializable;

public class Activity implements Serializable {

    private int id;
    private String name;
    private double price;
    private int availability;
    private String description;
    private String imageUri;

    public Activity(int id, String name, double price, int availability, String description, String imageUri) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.availability = availability;
        this.description = description;
        this.imageUri = imageUri;
    }

    public Activity(String name, double price, int availability, String description, String imageUri) {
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