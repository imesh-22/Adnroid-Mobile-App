package com.example.ecostayretreat;

import java.io.Serializable;

public class RoomBooking implements Serializable {
    private int id;
    private int userId;
    private int roomId;
    private String roomName;
    private int nights;
    private double totalPrice;
    private String bookingDate;

    public RoomBooking(int id, int userId, int roomId, String roomName, int nights, double totalPrice, String bookingDate) {
        this.id = id;
        this.userId = userId;
        this.roomId = roomId;
        this.roomName = roomName;
        this.nights = nights;
        this.totalPrice = totalPrice;
        this.bookingDate = bookingDate;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getRoomId() { return roomId; }
    public String getRoomName() { return roomName; }
    public int getNights() { return nights; }
    public double getTotalPrice() { return totalPrice; }
    public String getBookingDate() { return bookingDate; }
}