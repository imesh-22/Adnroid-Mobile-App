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

public class AddActivityActivity extends AppCompatActivity {

     private Button submitButton;
    private ImageButton selectImageButton;
    private ImageView activityImageView;
    private TextInputEditText nameEditText, priceEditText, availabilityEditText, descriptionEditText;

    private Uri activityImageUri;
    private DatabaseHelper databaseHelper;
    private Activity activityToUpdate; // This will hold the activity object if we are in update mode

    private final ActivityResultLauncher<Intent> pickImageLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Uri selectedImageUri = result.getData().getData();
                    if (selectedImageUri != null) {
                        activityImageUri = selectedImageUri;
                        activityImageView.setImageURI(activityImageUri);
                        getContentResolver().takePersistableUriPermission(
                                activityImageUri,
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
        setContentView(R.layout.activity_add_activity);

        initViews();
        databaseHelper = new DatabaseHelper(this);

        // Check if we are updating an existing activity
        if (getIntent().hasExtra("activity_to_update")) {
            activityToUpdate = (Activity) getIntent().getSerializableExtra("activity_to_update");
            if (activityToUpdate != null) {
                // Pre-fill the fields with the existing activity data
                nameEditText.setText(activityToUpdate.getName());
                priceEditText.setText(String.valueOf(activityToUpdate.getPrice()));
                availabilityEditText.setText(String.valueOf(activityToUpdate.getAvailability()));
                descriptionEditText.setText(activityToUpdate.getDescription());
                activityImageUri = Uri.parse(activityToUpdate.getImageUri());
                activityImageView.setImageURI(activityImageUri);
                submitButton.setText("UPDATE ACTIVITY");
            }
        }

        setupListeners();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.add_activity_main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void initViews() {
         submitButton = findViewById(R.id.add_activity_submit_button);
        selectImageButton = findViewById(R.id.add_activity_select_image_button);
        activityImageView = findViewById(R.id.add_activity_image_view);
        nameEditText = findViewById(R.id.add_activity_name_edittext);
        priceEditText = findViewById(R.id.add_activity_price_edittext);
        availabilityEditText = findViewById(R.id.add_activity_availability_edittext);
        descriptionEditText = findViewById(R.id.add_activity_description_edittext);
    }

    private void setupListeners() {
         submitButton.setOnClickListener(v -> saveActivity());
        selectImageButton.setOnClickListener(v -> openImagePicker());
    }

    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("image/*");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        pickImageLauncher.launch(intent);
    }

    private void saveActivity() {
        String activityName = nameEditText.getText().toString().trim();
        String priceString = priceEditText.getText().toString().trim();
        String availabilityString = availabilityEditText.getText().toString().trim();
        String activityDescription = descriptionEditText.getText().toString().trim();

        if (activityName.isEmpty() || priceString.isEmpty() || availabilityString.isEmpty() || activityDescription.isEmpty() || activityImageUri == null) {
            Toast.makeText(this, "Please fill in all fields and select an image", Toast.LENGTH_SHORT).show();
            return;
        }

        double activityPrice = Double.parseDouble(priceString);
        int activityAvailability = Integer.parseInt(availabilityString);
        String imageUriString = activityImageUri.toString();

        long result;
        if (activityToUpdate == null) {
            // Add a new activity
            Activity newActivity = new Activity(activityName, activityPrice, activityAvailability, activityDescription, imageUriString);
            result = databaseHelper.insertActivity(newActivity);
            if (result != -1) {
                Toast.makeText(this, "Activity added successfully!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Failed to add activity. Activity name may already exist.", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Update the existing activity
            activityToUpdate = new Activity(activityToUpdate.getId(), activityName, activityPrice, activityAvailability, activityDescription, imageUriString);
            result = databaseHelper.updateActivity(activityToUpdate);
            if (result > 0) {
                Toast.makeText(this, "Activity updated successfully!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Failed to update activity.", Toast.LENGTH_SHORT).show();
            }
        }
        finish();
    }
}