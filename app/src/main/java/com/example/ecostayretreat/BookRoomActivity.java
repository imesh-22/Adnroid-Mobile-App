package com.example.ecostayretreat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.List;

public class BookRoomActivity extends AppCompatActivity implements UserRoomsAdapter.OnItemClickListener {

    private RecyclerView roomsRecyclerView;
    private UserRoomsAdapter roomsAdapter;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_room);

        // Initialize the database helper and RecyclerView
        databaseHelper = new DatabaseHelper(this);
        roomsRecyclerView = findViewById(R.id.rooms_recycler_view);
        roomsRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Load rooms when the activity is created
        loadRooms();


    }

    private void loadRooms() {
        List<Room> roomList = databaseHelper.getAllRooms();
        if (roomList != null) {
            // Initialize the adapter with the list and set 'this' as the click listener
            roomsAdapter = new UserRoomsAdapter(this, roomList, this);
            roomsRecyclerView.setAdapter(roomsAdapter);
        } else {
            Toast.makeText(this, "No rooms found.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onViewClick(Room room) {
        // Create an intent to start the ViewRoomActivity
        Intent intent = new Intent(this, ViewRoomActivity.class);

        // Pass the entire Room object to the new activity.
        // The Room class MUST implement the Serializable interface for this to work.
        intent.putExtra("selected_room", room);

        // Start the new activity
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh the room list every time the activity is resumed
        // This is important if you expect changes from other activities (e.g., a booking page)
        loadRooms();
    }
}