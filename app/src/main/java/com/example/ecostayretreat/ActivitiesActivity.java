package com.example.ecostayretreat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ActivitiesActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;
    private RecyclerView activitiesRecyclerView;
    private ActivitiesAdapter activitiesAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activities);

        databaseHelper = new DatabaseHelper(this);

        // Initialize views
        Button addActivityButton = findViewById(R.id.add_activity_button);
         activitiesRecyclerView = findViewById(R.id.activities_recyclerview);

        // Setup RecyclerView
        activitiesAdapter = new ActivitiesAdapter(this, null, new ActivitiesAdapter.OnItemClickListener() {
            @Override
            public void onUpdateClick(Activity activity) {
                // Handle update button click
                Intent intent = new Intent(ActivitiesActivity.this, AddActivityActivity.class);
                intent.putExtra("activity_to_update", activity); // Pass the activity object
                startActivity(intent);
            }

            @Override
            public void onDeleteClick(Activity activity) {
                // Handle delete button click with a confirmation dialog
                showDeleteConfirmationDialog(activity);
            }
        });
        activitiesRecyclerView.setAdapter(activitiesAdapter);

        // Set listeners
        addActivityButton.setOnClickListener(v -> {
            Intent intent = new Intent(ActivitiesActivity.this, AddActivityActivity.class);
            startActivity(intent);
        });



        // Apply window insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh the list of activities every time the activity is resumed
        loadActivities();
    }

    private void loadActivities() {
        List<Activity> activityList = databaseHelper.getAllActivities();
        activitiesAdapter.setActivityList(activityList);
    }

    private void showDeleteConfirmationDialog(Activity activity) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Activity")
                .setMessage("Are you sure you want to delete " + activity.getName() + "?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    // Perform the delete operation
                    int rowsAffected = databaseHelper.deleteActivity(activity.getId());
                    if (rowsAffected > 0) {
                        Toast.makeText(ActivitiesActivity.this, "Activity deleted successfully", Toast.LENGTH_SHORT).show();
                        loadActivities(); // Refresh the list
                    } else {
                        Toast.makeText(ActivitiesActivity.this, "Failed to delete activity", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}