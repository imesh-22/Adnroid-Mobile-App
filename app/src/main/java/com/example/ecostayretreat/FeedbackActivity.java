package com.example.ecostayretreat;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class FeedbackActivity extends AppCompatActivity {

    private EditText subjectEditText, descriptionEditText;
    private ImageView star1, star2, star3, star4, star5;
    private Button submitButton, selectImageButton;
    private DatabaseHelper databaseHelper;
    private int selectedRating = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_feedback);

        // Initialize UI components from XML
        subjectEditText = findViewById(R.id.subject_edit_text);
        descriptionEditText = findViewById(R.id.description_edit_text);
        star1 = findViewById(R.id.star_1);
        star2 = findViewById(R.id.star_2);
        star3 = findViewById(R.id.star_3);
        star4 = findViewById(R.id.star_4);
        star5 = findViewById(R.id.star_5);
        submitButton = findViewById(R.id.submit_button);
        selectImageButton = findViewById(R.id.select_image_button); // Assuming this ID exists

        // Initialize DatabaseHelper
        databaseHelper = new DatabaseHelper(this);

        // Set up star rating click listeners
        setupStarRating();

        // Set up submit button click listener
        submitButton.setOnClickListener(v -> submitFeedback());

        // Set up back button click listener
        findViewById(R.id.back_button).setOnClickListener(v -> finish());

        // Apply window insets to handle system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void setupStarRating() {
        ImageView[] stars = {star1, star2, star3, star4, star5};
        for (int i = 0; i < stars.length; i++) {
            final int rating = i + 1;
            stars[i].setOnClickListener(v -> {
                selectedRating = rating;
                updateStarColors(rating);
            });
        }
    }

    private void updateStarColors(int rating) {
        ImageView[] stars = {star1, star2, star3, star4, star5};
        for (int i = 0; i < stars.length; i++) {
            if (i < rating) {
                stars[i].setColorFilter(getResources().getColor(R.color.yellow_primary));
            } else {
                stars[i].setColorFilter(getResources().getColor(android.R.color.darker_gray));
            }
        }
    }

    private void submitFeedback() {
        String subject = subjectEditText.getText().toString().trim();
        String description = descriptionEditText.getText().toString().trim();

        // Basic validation for required fields
        if (TextUtils.isEmpty(subject) || TextUtils.isEmpty(description) || selectedRating == 0) {
            Toast.makeText(this, "Please fill out all fields and provide a rating.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Get the current user's ID from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("user_prefs", MODE_PRIVATE);
        int userId = sharedPreferences.getInt("user_id", -1);

        if (userId == -1) {
            Toast.makeText(this, "User not logged in. Cannot submit feedback.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Insert feedback into the database
        long result = databaseHelper.insertFeedback(userId, subject, description, selectedRating, null); // Image URI is null for now

        if (result != -1) {
            Toast.makeText(this, "Feedback submitted successfully! Thank you. 😊", Toast.LENGTH_LONG).show();
            finish(); // Close the activity after successful submission
        } else {
            Toast.makeText(this, "Failed to submit feedback. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }
}