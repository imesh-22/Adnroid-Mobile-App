package com.example.ecostayretreat;

import android.os.Bundle;
import android.widget.ImageButton; // Import the ImageButton class
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class AdminBookedActivityActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_booked_activities);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize the DatabaseHelper
        databaseHelper = new DatabaseHelper(this);

        // Fetch data from the database
        List<BookedActivity> bookedActivities = fetchBookedActivitiesFromDb();

        // Initialize RecyclerView
        RecyclerView recyclerView = findViewById(R.id.booked_activities_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Create and set the adapter
        BookedActivitiesAdapter adapter = new BookedActivitiesAdapter(bookedActivities);
        recyclerView.setAdapter(adapter);
    }

    /**
     * Fetches all activity bookings from the database and converts them into
     * a list of BookedActivity objects.
     */
    private List<BookedActivity> fetchBookedActivitiesFromDb() {
        List<BookedActivity> activitiesForDisplay = new ArrayList<>();
        List<ActivityBooking> allBookings = databaseHelper.getAllActivityBookings();

        for (ActivityBooking booking : allBookings) {
            // Get the user who booked the activity to get their name
            User user = databaseHelper.getUserById(booking.getUserId());
            String bookedByUsername = (user != null) ? user.getUsername() : "Unknown User";

            // For now, we'll hardcode the status as "PENDING".
            // You can add a `status` column to your booking table later for dynamic status.
            String status = "PENDING"; // Or implement logic to determine status

            // Get the image resource for the activity
            // Since your database stores image URIs as strings, you need to handle that.
            // For simplicity, we'll use a hardcoded drawable for now.
            // If the URI is a drawable name, you can get the resource ID like this:
            // int imageResource = getResources().getIdentifier(booking.getImageUri(), "drawable", getPackageName());
            int imageResource = R.drawable.none; // Placeholder image

            // Create a BookedActivity object and add it to the list
            BookedActivity bookedActivity = new BookedActivity(
                    booking.getActivityName(),
                    bookedByUsername,
                    "#" + booking.getId(),
                    booking.getBookingDate(),
                    status,
                    imageResource
            );
            activitiesForDisplay.add(bookedActivity);
        }
        return activitiesForDisplay;
    }
}