package com.example.ecostayretreat;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdminActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin);

        // Find the 'Manage Rooms' button by its ID from the XML layout
        ImageButton manageRoomsBtn = findViewById(R.id.manage_rooms_btn);

        // Find the new 'Manage Activities' button by its ID
        ImageButton manageActivitiesBtn = findViewById(R.id.manage_activities_btn);

        // Find the 'Booked Rooms' button by its ID
        ImageButton bookedroomsBtn = findViewById(R.id.view_booked_rooms_btn);

        // Find the new 'Manage Feedback' button by its ID
        ImageButton manageFeedbackBtn = findViewById(R.id.manage_feedback_btn);

        // Find the new 'Booked Activities' button by its ID
        ImageButton bookedActivitiesBtn = findViewById(R.id.booked_activities_btn);

        // Find the new 'Manage Users' button by its ID
        ImageButton manageUsersBtn = findViewById(R.id.manage_users_btn);




        // Set a click listener on the 'Manage Rooms' button
        manageRoomsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an Intent to navigate to RoomsActivity
                Intent intent = new Intent(AdminActivity.this, RoomsActivity.class);
                // Start the new activity
                startActivity(intent);
            }
        });



        // Set a click listener on the 'Manage Activities' button
        manageActivitiesBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an Intent to navigate to a new activity (e.g., ActivitiesActivity)
                Intent intent = new Intent(AdminActivity.this, ActivitiesActivity.class);
                // Start the new activity
                startActivity(intent);
            }
        });

        // Set a click listener on the 'Booked Rooms' button
        bookedroomsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an Intent to navigate to a new activity (e.g., Admin_BookedRooms)
                Intent intent = new Intent(AdminActivity.this, AdminBookedRoomsActivity.class);
                // Start the new activity
                startActivity(intent);
            }
        });

        // Set a click listener on the new 'Manage Feedback' button
        manageFeedbackBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an Intent to navigate to a new activity (e.g., FeedbackActivity)
                Intent intent = new Intent(AdminActivity.this, AdminFeedbacksActivity.class);
                // Start the new activity
                startActivity(intent);
            }
        });

        // Set a click listener on the new 'Booked Activities' button
        bookedActivitiesBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an Intent to navigate to a new activity (e.g., Admin_BookedActivities)
                Intent intent = new Intent(AdminActivity.this, AdminBookedActivityActivity.class);
                // Start the new activity
                startActivity(intent);
            }
        });

        // Set a click listener on the new 'Manage Users' button
        manageUsersBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an Intent to navigate to the new AdminManageUsersActivity
                Intent intent = new Intent(AdminActivity.this, AdminUsersActivity.class);
                // Start the new activity
                startActivity(intent);
            }
        });




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}