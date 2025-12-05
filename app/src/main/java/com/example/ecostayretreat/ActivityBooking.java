package com.example.ecostayretreat;

import java.io.Serializable;

public class ActivityBooking implements Serializable {
    private int id;
    private int userId;
    private int activityId;
    private String activityName;
    private int persons;
    private double totalPrice;
    private String bookingDate;

    public ActivityBooking(int id, int userId, int activityId, String activityName, int persons, double totalPrice, String bookingDate) {
        this.id = id;
        this.userId = userId;
        this.activityId = activityId;
        this.activityName = activityName;
        this.persons = persons;
        this.totalPrice = totalPrice;
        this.bookingDate = bookingDate;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getActivityId() { return activityId; }
    public String getActivityName() { return activityName; }
    public int getPersons() { return persons; }
    public double getTotalPrice() { return totalPrice; }
    public String getBookingDate() { return bookingDate; }
}