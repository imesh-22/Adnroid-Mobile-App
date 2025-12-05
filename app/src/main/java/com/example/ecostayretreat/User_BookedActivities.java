package com.example.ecostayretreat;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class User_BookedActivities extends AppCompatActivity {

    private DatabaseHelper databaseHelper;
    private int loggedInUserId;
    private LinearLayout bookingsContainer;
    private TextView noBookingsTextView;
    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_booked_activities);

        // Apply window insets to handle system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components
        bookingsContainer = findViewById(R.id.bookings_container);
        noBookingsTextView = findViewById(R.id.no_bookings_text);
        backButton = findViewById(R.id.back_button);

        // Initialize DatabaseHelper
        databaseHelper = new DatabaseHelper(this);

        // Get the logged-in user's ID from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("user_prefs", Context.MODE_PRIVATE);
        loggedInUserId = sharedPreferences.getInt("user_id", -1);

        // Set up the back button
        if (backButton != null) {
            backButton.setOnClickListener(v -> finish());
        }

        // Check if user is logged in and load bookings
        if (loggedInUserId != -1) {
            loadBookedActivities();
        } else {
            Toast.makeText(this, "Please log in to view your bookings.", Toast.LENGTH_SHORT).show();
            // Show a message if no user is logged in
            noBookingsTextView.setText("You are not logged in.");
            noBookingsTextView.setVisibility(View.VISIBLE);
        }
    }

    private void loadBookedActivities() {
        // Query the database for the logged-in user's activity bookings
        List<ActivityBooking> userBookings = databaseHelper.getActivityBookingsByUserId(loggedInUserId);

        // Check if there are any bookings
        if (userBookings.isEmpty()) {
            // Show a message if no bookings are found
            noBookingsTextView.setVisibility(View.VISIBLE);
        } else {
            // Hide the "no bookings" message and populate the list
            noBookingsTextView.setVisibility(View.GONE);
            for (ActivityBooking booking : userBookings) {
                addBookingView(booking);
            }
        }
    }

    private void addBookingView(ActivityBooking booking) {
        // Inflate a new CardView from the XML layout
        View bookingView = getLayoutInflater().inflate(R.layout.item_booked_activity, bookingsContainer, false);

        // Find the TextViews and ImageView in the inflated layout
        TextView activityName = bookingView.findViewById(R.id.booked_activity_name);
        TextView bookingDetails = bookingView.findViewById(R.id.booked_activity_details);
        ImageView activityImage = bookingView.findViewById(R.id.booked_activity_image);

        // Populate the views with data from the ActivityBooking object
        activityName.setText(booking.getActivityName());
        String details = "Persons: " + booking.getPersons() +
                "\nTotal Price: " + String.format("%,.2f LKR", booking.getTotalPrice()) +
                "\nDate: " + booking.getBookingDate();
        bookingDetails.setText(details);

        // Fetch the activity's image URI from the Activity table using the activity ID.
        String activityImageUri = databaseHelper.getActivityImageUri(booking.getActivityId());
        if (activityImageUri != null) {
            try {
                activityImage.setImageURI(Uri.parse(activityImageUri));
            } catch (Exception e) {
                Log.e("User_BookedActivities", "Error loading image: " + e.getMessage());
                activityImage.setImageResource(R.drawable.none); // Fallback
            }
        } else {
            activityImage.setImageResource(R.drawable.none); // Fallback
        }

        // Add the dynamically created CardView to the container
        bookingsContainer.addView(bookingView);
    }
}