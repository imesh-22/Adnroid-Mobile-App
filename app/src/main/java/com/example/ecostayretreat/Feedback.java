package com.example.ecostayretreat;

public class Feedback {
    private int feedbackId;
    private int userId;
    private String subject;
    private String description;
    private int rating;
    private String date;

    public Feedback(int feedbackId, int userId, String subject, String description, int rating, String date) {
        this.feedbackId = feedbackId;
        this.userId = userId;
        this.subject = subject;
        this.description = description;
        this.rating = rating;
        this.date = date;
    }

    public int getFeedbackId() {
        return feedbackId;
    }

    public int getUserId() {
        return userId;
    }

    public String getSubject() {
        return subject;
    }

    public String getDescription() {
        return description;
    }

    public int getRating() {
        return rating;
    }

    public String getDate() {
        return date;
    }
}