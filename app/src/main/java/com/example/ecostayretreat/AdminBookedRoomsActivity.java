package com.example.ecostayretreat;

import android.os.Bundle;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView; // Import for the BottomNavigationView

public class AdminBookedRoomsActivity extends AppCompatActivity {

    // 1. Declare UI components based on the XML IDs
    private TextView totalRoomsValue;
    private TextView totalBookingsValue;
    private TextView totalRevenueValue;
    private RecyclerView bookedActivitiesRecyclerView;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        // This links the Java code to your XML layout file
        setContentView(R.layout.activity_admin_booked_rooms);

        // 2. Initialize the UI components by finding them using their XML IDs
        initializeViews();

        // 3. (Optional) Example of updating the stats TextViews programmatically
        updateStats(35, 15, "LKR 75,000");

        // 4. (TODO) Setup the RecyclerView adapter and populate data
        // setupRecyclerView();

        // 5. (TODO) Setup the Bottom Navigation Bar listeners
        // setupBottomNavigation();

        // Edge-to-edge system bar handling
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void initializeViews() {
        // Stats
        totalRoomsValue = findViewById(R.id.total_rooms_value);
        totalBookingsValue = findViewById(R.id.total_bookings_value);
        totalRevenueValue = findViewById(R.id.total_revenue_value);

        // List
        bookedActivitiesRecyclerView = findViewById(R.id.booked_activities_recycler_view);

        // Navigation
        bottomNavigationView = findViewById(R.id.bottom_navigation_bar);
    }

    // Example method to dynamically set the statistical values
    private void updateStats(int totalRooms, int totalBookings, String totalRevenue) {
        totalRoomsValue.setText(String.valueOf(totalRooms));
        totalBookingsValue.setText(String.valueOf(totalBookings));
        totalRevenueValue.setText(totalRevenue);
    }

    // You would add methods like setupRecyclerView() and setupBottomNavigation()
    // here to add the main functionality to the screen.
}