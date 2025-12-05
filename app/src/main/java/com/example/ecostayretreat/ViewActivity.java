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

public class ViewActivity extends AppCompatActivity {

    private Activity selectedActivity;
    private TextView activityName, activityPrice, activityAvailability, activityId, activityDescription, personsCountTextView;
    private ImageView activityImage;
    private ImageButton minusButton, plusButton;
    private Button bookNowButton;
    private int personsCount = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        activityName = findViewById(R.id.activity_name_detail);
        activityPrice = findViewById(R.id.activity_price_detail);
        activityAvailability = findViewById(R.id.activity_availability_detail);
        activityId = findViewById(R.id.activity_id);
        activityDescription = findViewById(R.id.activity_description);
        activityImage = findViewById(R.id.activity_main_image);

        minusButton = findViewById(R.id.minus_button);
        plusButton = findViewById(R.id.plus_button);
        personsCountTextView = findViewById(R.id.persons_count);
        bookNowButton = findViewById(R.id.book_now_button);

        // Retrieve the Activity object from the Intent
        if (getIntent().hasExtra("selected_activity")) {
            selectedActivity = (Activity) getIntent().getSerializableExtra("selected_activity");
            if (selectedActivity != null) {
                displayActivityDetails();
                setAvailabilityButtons();
            } else {
                Toast.makeText(this, "Error: Activity data not found.", Toast.LENGTH_SHORT).show();
            }
        }




        // Set up person count buttons
        minusButton.setOnClickListener(v -> {
            if (personsCount > 1) {
                personsCount--;
                personsCountTextView.setText(String.valueOf(personsCount));
            }
        });

        plusButton.setOnClickListener(v -> {
            // Check against remaining availability
            if (personsCount < selectedActivity.getAvailability()) {
                personsCount++;
                personsCountTextView.setText(String.valueOf(personsCount));
            } else {
                Toast.makeText(this, "Cannot exceed remaining availability.", Toast.LENGTH_SHORT).show();
            }
        });

        // Set up Book Now button
        bookNowButton.setOnClickListener(v -> {
            if (selectedActivity.getAvailability() > 0 && personsCount > 0) {
                bookActivity();
            } else {
                Toast.makeText(this, "This activity is currently not available for booking.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void displayActivityDetails() {
        // Set text views with data from the selected Activity object
        activityName.setText(selectedActivity.getName());
        activityId.setText("ID-#00" + selectedActivity.getId());
        activityPrice.setText(String.format("%,.2f LKR", selectedActivity.getPrice()));
        activityDescription.setText(selectedActivity.getDescription());
        personsCountTextView.setText(String.valueOf(personsCount)); // Default to 1 person

        // Set availability status text and color
        if (selectedActivity.getAvailability() > 0) {
            activityAvailability.setText("Available: " + selectedActivity.getAvailability());
            activityAvailability.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        } else {
            activityAvailability.setText("Sold Out");
            activityAvailability.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            bookNowButton.setEnabled(false); // Disable booking
            minusButton.setEnabled(false);
            plusButton.setEnabled(false);
        }

        // Load image from URI
        if (selectedActivity.getImageUri() != null && !selectedActivity.getImageUri().isEmpty()) {
            try {
                activityImage.setImageURI(Uri.parse(selectedActivity.getImageUri()));
            } catch (Exception e) {
                activityImage.setImageResource(R.drawable.none); // Default fallback
            }
        } else {
            activityImage.setImageResource(R.drawable.none); // Default fallback
        }
    }

    private void setAvailabilityButtons() {
        if (selectedActivity.getAvailability() <= 0) {
            bookNowButton.setEnabled(false);
            plusButton.setEnabled(false);
            minusButton.setEnabled(false);
        } else {
            bookNowButton.setEnabled(true);
            plusButton.setEnabled(true);
            minusButton.setEnabled(true);
        }
    }

    private void bookActivity() {
        // Get the current logged-in user ID
        SharedPreferences sharedPreferences = getSharedPreferences("user_prefs", Context.MODE_PRIVATE);
        int userId = sharedPreferences.getInt("user_id", -1);

        if (userId == -1) {
            Toast.makeText(this, "Please log in to book an activity.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Get booking details
        int activityId = selectedActivity.getId();
        String activityName = selectedActivity.getName();
        double totalPrice = selectedActivity.getPrice() * personsCount;
        String bookingDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        long result = dbHelper.insertActivityBooking(userId, activityId, activityName, personsCount, totalPrice, bookingDate);

        if (result != -1) {
            // Update availability in the original activities table
            dbHelper.updateActivityAvailability(activityId, -personsCount);
            Toast.makeText(this, "Booking successful!", Toast.LENGTH_SHORT).show();
            // Go back to the previous screen or show a confirmation
            finish();
        } else {
            Toast.makeText(this, "Booking failed. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }
}