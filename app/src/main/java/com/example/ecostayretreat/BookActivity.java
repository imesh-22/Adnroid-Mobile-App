package com.example.ecostayretreat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class BookActivity extends AppCompatActivity {

    private RecyclerView activitiesRecyclerView;
    private UserActivitiesAdapter activitiesAdapter;
    private List<Activity> activityList;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_book);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        databaseHelper = new DatabaseHelper(this);

        activitiesRecyclerView = findViewById(R.id.activities_recycler_view);
        activitiesRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        activityList = new ArrayList<>();

        activitiesAdapter = new UserActivitiesAdapter(this, activityList, new UserActivitiesAdapter.OnItemClickListener() {
            @Override
            public void onViewClick(Activity activity) {
                // Create an Intent to navigate to ViewActivity
                Intent intent = new Intent(BookActivity.this, ViewActivity.class);
                // Pass the clicked activity object to the new activity
                intent.putExtra("selected_activity", activity);
                startActivity(intent);
            }
        });
        activitiesRecyclerView.setAdapter(activitiesAdapter);

        loadActivities();


    }

    private void loadActivities() {
        List<Activity> fetchedActivities = databaseHelper.getAllActivities();
        if (fetchedActivities != null && !fetchedActivities.isEmpty()) {
            activityList.clear();
            activityList.addAll(fetchedActivities);
            activitiesAdapter.setActivityList(activityList);
        } else {
            Toast.makeText(this, "No activities found.", Toast.LENGTH_SHORT).show();
        }
    }
}