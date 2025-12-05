package com.example.ecostayretreat;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import de.hdodenhof.circleimageview.CircleImageView;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class HomeActivity extends AppCompatActivity {

    private String loggedInUsername;
    private CircleImageView profileImageView; // Declare the CircleImageView

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        // Find views
        TextView greetingTextView = findViewById(R.id.greeting_text);
        profileImageView = findViewById(R.id.profile_image); // Find the CircleImageView

        // Retrieve the username from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("user_prefs", Context.MODE_PRIVATE);
        loggedInUsername = sharedPreferences.getString("current_user", null);

        // Set up the user greeting and load the profile image
        loadUserProfile();

        // Initialize ImageButtons
        ImageButton bookRoomsBtn = findViewById(R.id.book_rooms_image_btn);
        ImageButton bookActivityBtn = findViewById(R.id.book_activity_btn);
        ImageButton roomsHistoryBtn = findViewById(R.id.book_history_btn);
        ImageButton activityHistoryBtn = findViewById(R.id.activity_history_btn);
        ImageButton aboutResortBtn = findViewById(R.id.about_resort_btn);
        ImageButton feedbackBtn = findViewById(R.id.feedback_btn);

        // Set up click listeners for each button
        bookRoomsBtn.setOnClickListener(v -> {
            Intent roomsIntent = new Intent(HomeActivity.this, BookRoomActivity.class);
            startActivity(roomsIntent);
        });

        bookActivityBtn.setOnClickListener(v -> {
            Intent activityIntent = new Intent(HomeActivity.this, BookActivity.class);
            startActivity(activityIntent);
        });


        roomsHistoryBtn.setOnClickListener(v -> {
            Intent bookedroomsIntent = new Intent(HomeActivity.this, User_BookedRooms.class);
            startActivity(bookedroomsIntent);
        });


// This is the corrected line to navigate to the FeedbackActivity
        aboutResortBtn.setOnClickListener(v -> {
            Intent aboutIntent = new Intent(HomeActivity.this, AboutActivity.class);
            startActivity(aboutIntent);
        });


        // This is the corrected line to navigate to the FeedbackActivity
        feedbackBtn.setOnClickListener(v -> {
            Intent feedbackIntent = new Intent(HomeActivity.this, FeedbackActivity.class);
            startActivity(feedbackIntent);
        });

        // This is the corrected line to navigate to the FeedbackActivity
        activityHistoryBtn.setOnClickListener(v -> {
            Intent activityhistiryIntent = new Intent(HomeActivity.this, User_BookedActivities.class);
            startActivity(activityhistiryIntent);
        });



        // Initialize BottomNavigationView
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation_bar);

        // Set up listener for the bottom navigation bar
        bottomNavigationView.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.navigation_profile) {
                Intent profileIntent = new Intent(HomeActivity.this, ManageAccountActivity.class);
                profileIntent.putExtra("USERNAME", loggedInUsername);
                startActivity(profileIntent);
                return true;
            }
            return false;
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // This is crucial. When the user returns from the profile edit screen,
        // this method is called, allowing you to reload the user data and image.
        loadUserProfile();
    }

    private void loadUserProfile() {
        // Retrieve username from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("user_prefs", Context.MODE_PRIVATE);
        loggedInUsername = sharedPreferences.getString("current_user", null);

        if (loggedInUsername != null && !loggedInUsername.isEmpty()) {
            // Initialize DatabaseHelper
            DatabaseHelper databaseHelper = new DatabaseHelper(this);
            // Get the user object from the database
            User user = databaseHelper.getUser(loggedInUsername);

            if (user != null) {
                // Update the greeting text with the username
                TextView greetingTextView = findViewById(R.id.greeting_text);
                greetingTextView.setText("Hi, " + user.getUsername());

                // Load the profile image
                String profileImageUriString = user.getProfileImageUri();
                if (profileImageUriString != null && !profileImageUriString.isEmpty()) {
                    try {
                        Uri imageUri = Uri.parse(profileImageUriString);
                        profileImageView.setImageURI(imageUri);
                    } catch (Exception e) {
                        e.printStackTrace();
                        // Fallback to a default image if URI is invalid
                        profileImageView.setImageResource(R.drawable.nuwantha_profile);
                    }
                } else {
                    // Set a default image if no URI is stored
                    profileImageView.setImageResource(R.drawable.nuwantha_profile);
                }
            } else {
                // Fallback if the user is not found in the database
                TextView greetingTextView = findViewById(R.id.greeting_text);
                greetingTextView.setText("Hi, User");
                profileImageView.setImageResource(R.drawable.nuwantha_profile);
            }
        } else {
            // Handle the case where no username was passed
            TextView greetingTextView = findViewById(R.id.greeting_text);
            greetingTextView.setText("Hi, User");
            profileImageView.setImageResource(R.drawable.nuwantha_profile);
        }
    }

    private void navigateToDashboard(String buttonName) {
        Toast.makeText(this, "Redirecting to " + buttonName, Toast.LENGTH_SHORT).show();
    }
}