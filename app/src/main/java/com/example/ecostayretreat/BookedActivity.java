package com.example.ecostayretreat;

public class BookedActivity {
    private String title;
    private String bookedBy;
    private String bookId;
    private String date;
    private String status;
    private int imageResource;

    public BookedActivity(String title, String bookedBy, String bookId, String date, String status, int imageResource) {
        this.title = title;
        this.bookedBy = bookedBy;
        this.bookId = bookId;
        this.date = date;
        this.status = status;
        this.imageResource = imageResource;
    }

    public String getTitle() {
        return title;
    }

    public String getBookedBy() {
        return bookedBy;
    }

    public String getBookId() {
        return bookId;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public int getImageResource() {
        return imageResource;
    }
}