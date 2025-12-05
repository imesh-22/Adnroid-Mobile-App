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

public class RoomsActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;
    private RecyclerView roomsRecyclerView;
    private RoomsAdapter roomsAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rooms);

        databaseHelper = new DatabaseHelper(this);

        // Initialize views
        Button addRoomButton = findViewById(R.id.add_room_button);

        roomsRecyclerView = findViewById(R.id.rooms_recyclerview);

        // Setup RecyclerView
        roomsAdapter = new RoomsAdapter(this, null, new RoomsAdapter.OnItemClickListener() {
            @Override
            public void onUpdateClick(Room room) {
                // Handle update button click
                Intent intent = new Intent(RoomsActivity.this, AddRoomActivity.class);
                intent.putExtra("room_to_update", room); // Pass the room object
                startActivity(intent);
            }

            @Override
            public void onDeleteClick(Room room) {
                // Handle delete button click with a confirmation dialog
                showDeleteConfirmationDialog(room);
            }
        });
        roomsRecyclerView.setAdapter(roomsAdapter);

        // Set listeners
        addRoomButton.setOnClickListener(v -> {
            Intent intent = new Intent(RoomsActivity.this, AddRoomActivity.class);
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
        // Refresh the list of rooms every time the activity is resumed
        loadRooms();
    }

    private void loadRooms() {
        List<Room> roomList = databaseHelper.getAllRooms();
        roomsAdapter.setRoomList(roomList);
    }

    private void showDeleteConfirmationDialog(Room room) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Room")
                .setMessage("Are you sure you want to delete " + room.getName() + "?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    // Perform the delete operation
                    int rowsAffected = databaseHelper.deleteRoom(room.getId());
                    if (rowsAffected > 0) {
                        Toast.makeText(RoomsActivity.this, "Room deleted successfully", Toast.LENGTH_SHORT).show();
                        loadRooms(); // Refresh the list
                    } else {
                        Toast.makeText(RoomsActivity.this, "Failed to delete room", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}