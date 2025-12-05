package com.example.ecostayretreat;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ViewRoomActivity extends AppCompatActivity {

    private Room selectedRoom;
    private TextView roomName, roomPrice, roomAvailability, roomDescription, nightsCountTextView;
    private ImageView roomImage;
    private ImageButton
        minusButton, plusButton;
    private Button bookNowButton;
    private int nightsCount = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_room);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        roomName = findViewById(R.id.room_name_detail);
        roomPrice = findViewById(R.id.room_price_detail);
        roomAvailability = findViewById(R.id.room_availability_detail);
        roomDescription = findViewById(R.id.room_description);
        roomImage = findViewById(R.id.room_main_image);

        minusButton = findViewById(R.id.minus_button);
        plusButton = findViewById(R.id.plus_button);
        nightsCountTextView = findViewById(R.id.nights_count);
        bookNowButton = findViewById(R.id.book_now_button);

        // Retrieve the Room object from the Intent
        if (getIntent().hasExtra("selected_room")) {
            selectedRoom = (Room) getIntent().getSerializableExtra("selected_room");
            if (selectedRoom != null) {
                displayRoomDetails();
                setAvailabilityButtons();
            } else {
                Toast.makeText(this, "Error: Room data not found.", Toast.LENGTH_SHORT).show();
            }
        }






        // Set up nights count buttons
        minusButton.setOnClickListener(v -> {
            if (nightsCount > 1) {
                nightsCount--;
                nightsCountTextView.setText(String.valueOf(nightsCount));
            }
        });

        plusButton.setOnClickListener(v -> {
            nightsCount++;
            nightsCountTextView.setText(String.valueOf(nightsCount));
        });

        // Set up Book Now button
        bookNowButton.setOnClickListener(v -> {
            if (selectedRoom.getAvailability() > 0 && nightsCount > 0) {
                bookRoom();
            } else {
                Toast.makeText(this, "This room is currently not available for booking.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void displayRoomDetails() {
        roomName.setText(selectedRoom.getName());
        roomPrice.setText(String.format("%,.2f LKR", selectedRoom.getPrice()));
        roomDescription.setText(selectedRoom.getDescription());
        nightsCountTextView.setText(String.valueOf(nightsCount)); // Default to 1 night

        // Set availability status text and color
        if (selectedRoom.getAvailability() > 0) {
            roomAvailability.setText("Available: " + selectedRoom.getAvailability());
            roomAvailability.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        } else {
            roomAvailability.setText("Sold Out");
            roomAvailability.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            bookNowButton.setEnabled(false); // Disable booking
            minusButton.setEnabled(false);
            plusButton.setEnabled(false);
        }

        // Load image from URI
        if (selectedRoom.getImageUri() != null && !selectedRoom.getImageUri().isEmpty()) {
            try {
                roomImage.setImageURI(Uri.parse(selectedRoom.getImageUri()));
            } catch (Exception e) {
                roomImage.setImageResource(R.drawable.none); // Default fallback
            }
        } else {
            roomImage.setImageResource(R.drawable.none); // Default fallback
        }
    }

    private void setAvailabilityButtons() {
        if (selectedRoom.getAvailability() <= 0) {
            bookNowButton.setEnabled(false);
            plusButton.setEnabled(false);
            minusButton.setEnabled(false);
        } else {
            bookNowButton.setEnabled(true);
            plusButton.setEnabled(true);
            minusButton.setEnabled(true);
        }
    }

    private void bookRoom() {
        // Get the current logged-in user ID
        SharedPreferences sharedPreferences = getSharedPreferences("user_prefs", Context.MODE_PRIVATE);
        int userId = sharedPreferences.getInt("user_id", -1);

        if (userId == -1) {
            Toast.makeText(this, "Please log in to book a room.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Get booking details
        int roomId = selectedRoom.getId();
        String roomName = selectedRoom.getName();
        double totalPrice = selectedRoom.getPrice() * nightsCount;
        String bookingDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

        DatabaseHelper databaseHelper = new DatabaseHelper(this);
        // Correct the method call to insertRoomBooking
        long bookingId = databaseHelper.insertRoomBooking(
                userId,
                roomId,
                roomName,
                nightsCount,
                totalPrice,
                bookingDate
        );

        if (bookingId != -1) {
            // Update availability in the original rooms table
            databaseHelper.updateRoomAvailability(roomId, -1);
            Toast.makeText(this, "Room booked successfully!", Toast.LENGTH_SHORT).show();
            // Optionally, refresh the display or navigate back
            finish();
        } else {
            Toast.makeText(this, "Booking failed. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }
}