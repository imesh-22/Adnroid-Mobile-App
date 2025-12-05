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
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class User_BookedRooms extends AppCompatActivity {

    private DatabaseHelper databaseHelper;
    private int loggedInUserId;
    private LinearLayout bookingsContainer;
    private TextView noBookingsTextView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_booked_rooms);

        // Apply window insets to handle system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components
        bookingsContainer = findViewById(R.id.bookings_container);
        noBookingsTextView = findViewById(R.id.no_bookings_text);

        // Initialize DatabaseHelper
        databaseHelper = new DatabaseHelper(this);

        // Get the logged-in user's ID from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("user_prefs", Context.MODE_PRIVATE);
        loggedInUserId = sharedPreferences.getInt("user_id", -1);



        // Check if user is logged in and load bookings
        if (loggedInUserId != -1) {
            loadBookedRooms();
        } else {
            Toast.makeText(this, "Please log in to view your bookings.", Toast.LENGTH_SHORT).show();
            // Show a message if no user is logged in
            noBookingsTextView.setText("You are not logged in.");
            noBookingsTextView.setVisibility(View.VISIBLE);
        }
    }

    private void loadBookedRooms() {
        // Query the database for the logged-in user's room bookings
        List<RoomBooking> userBookings = databaseHelper.getRoomBookingsByUserId(loggedInUserId);

        // Check if there are any bookings
        if (userBookings.isEmpty()) {
            // Show a message if no bookings are found
            noBookingsTextView.setVisibility(View.VISIBLE);
        } else {
            // Hide the "no bookings" message and populate the list
            noBookingsTextView.setVisibility(View.GONE);
            for (RoomBooking booking : userBookings) {
                addBookingView(booking);
            }
        }
    }

    private void addBookingView(RoomBooking booking) {
        // Inflate a new CardView from the XML layout
        View bookingView = getLayoutInflater().inflate(R.layout.item_booked_room, bookingsContainer, false);

        // Find the TextViews and ImageView in the inflated layout
        TextView roomName = bookingView.findViewById(R.id.booked_room_name);
        TextView bookingDetails = bookingView.findViewById(R.id.booked_room_details);
        ImageView roomImage = bookingView.findViewById(R.id.booked_room_image);

        // Populate the views with data from the RoomBooking object
        roomName.setText(booking.getRoomName());
        String details = "Nights: " + booking.getNights() +
                "\nTotal Price: " + String.format("%,.2f LKR", booking.getTotalPrice()) +
                "\nDate: " + booking.getBookingDate();
        bookingDetails.setText(details);

        // You'll need to fetch the room's image URI from the Room table using the room ID.
        // This is a crucial missing piece that needs a new method in DatabaseHelper.
        String roomImageUri = databaseHelper.getRoomImageUri(booking.getRoomId());
        if (roomImageUri != null) {
            try {
                roomImage.setImageURI(Uri.parse(roomImageUri));
            } catch (Exception e) {
                Log.e("User_BookedRooms", "Error loading image: " + e.getMessage());
                roomImage.setImageResource(R.drawable.none); // Fallback
            }
        } else {
            roomImage.setImageResource(R.drawable.none); // Fallback
        }

        // Add the dynamically created CardView to the container
        bookingsContainer.addView(bookingView);
    }
}