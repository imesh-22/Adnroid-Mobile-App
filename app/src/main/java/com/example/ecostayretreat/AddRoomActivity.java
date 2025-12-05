package com.example.ecostayretreat;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class AddRoomActivity extends AppCompatActivity {


    private Button submitButton;
    private ImageButton selectImageButton;
    private ImageView roomImageView;
    private TextInputEditText nameEditText, priceEditText, availabilityEditText, descriptionEditText;

    private Uri roomImageUri;
    private DatabaseHelper databaseHelper;
    private Room roomToUpdate; // This will hold the room object if we are in update mode

    private final ActivityResultLauncher<Intent> pickImageLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Uri selectedImageUri = result.getData().getData();
                    if (selectedImageUri != null) {
                        roomImageUri = selectedImageUri;
                        roomImageView.setImageURI(roomImageUri);
                        getContentResolver().takePersistableUriPermission(
                                roomImageUri,
                                Intent.FLAG_GRANT_READ_URI_PERMISSION
                        );
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_room);

        initViews();
        databaseHelper = new DatabaseHelper(this);

        // Check if we are updating an existing room
        if (getIntent().hasExtra("room_to_update")) {
            roomToUpdate = (Room) getIntent().getSerializableExtra("room_to_update");
            if (roomToUpdate != null) {
                // Pre-fill the fields with the existing room data
                nameEditText.setText(roomToUpdate.getName());
                priceEditText.setText(String.valueOf(roomToUpdate.getPrice()));
                availabilityEditText.setText(String.valueOf(roomToUpdate.getAvailability()));
                descriptionEditText.setText(roomToUpdate.getDescription());
                roomImageUri = Uri.parse(roomToUpdate.getImageUri());
                roomImageView.setImageURI(roomImageUri);
                submitButton.setText("UPDATE ROOM");
            }
        }

        setupListeners();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.add_room_main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void initViews() {
         submitButton = findViewById(R.id.add_room_submit_button);
        selectImageButton = findViewById(R.id.add_room_select_image_button);
        roomImageView = findViewById(R.id.add_room_image_view);
        nameEditText = findViewById(R.id.add_room_name_edittext);
        priceEditText = findViewById(R.id.add_room_price_edittext);
        availabilityEditText = findViewById(R.id.add_room_availability_edittext);
        descriptionEditText = findViewById(R.id.add_room_description_edittext);
    }

    private void setupListeners() {

        submitButton.setOnClickListener(v -> saveRoom());
        selectImageButton.setOnClickListener(v -> openImagePicker());
    }

    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("image/*");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        pickImageLauncher.launch(intent);
    }

    private void saveRoom() {
        String roomName = nameEditText.getText().toString().trim();
        String priceString = priceEditText.getText().toString().trim();
        String availabilityString = availabilityEditText.getText().toString().trim();
        String roomDescription = descriptionEditText.getText().toString().trim();

        if (roomName.isEmpty() || priceString.isEmpty() || availabilityString.isEmpty() || roomDescription.isEmpty() || roomImageUri == null) {
            Toast.makeText(this, "Please fill in all fields and select an image", Toast.LENGTH_SHORT).show();
            return;
        }

        double roomPrice = Double.parseDouble(priceString);
        int roomAvailability = Integer.parseInt(availabilityString);
        String imageUriString = roomImageUri.toString();

        long result;
        if (roomToUpdate == null) {
            // Add a new room
            Room newRoom = new Room(roomName, roomPrice, roomAvailability, roomDescription, imageUriString);
            result = databaseHelper.insertRoom(newRoom);
            if (result != -1) {
                Toast.makeText(this, "Room added successfully!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Failed to add room. Room name may already exist.", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Update the existing room
            roomToUpdate = new Room(roomToUpdate.getId(), roomName, roomPrice, roomAvailability, roomDescription, imageUriString);
            result = databaseHelper.updateRoom(roomToUpdate);
            if (result > 0) {
                Toast.makeText(this, "Room updated successfully!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Failed to update room.", Toast.LENGTH_SHORT).show();
            }
        }
        finish();
    }
}