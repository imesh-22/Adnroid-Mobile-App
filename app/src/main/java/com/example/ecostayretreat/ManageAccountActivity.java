package com.example.ecostayretreat;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import de.hdodenhof.circleimageview.CircleImageView;

// NOTE: This class assumes you have a 'User' model class and a 'DatabaseHelper' class
// with methods: getUser(String), updateUser(String, String, String, String, String)
public class ManageAccountActivity extends AppCompatActivity {

    private String currentUsername;
    private TextView greetingTextView;
    private EditText nameEditText, emailEditText, passwordEditText, confirmPasswordEditText;
    private Button selectImageButton, updateButton;

    private CircleImageView profileImageView;
    private DatabaseHelper databaseHelper;
    private Uri profileImageUri; // Stores the newly selected image URI

    // ActivityResultLauncher for picking an image from the gallery
    private final ActivityResultLauncher<String> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    // Crucial for retaining read access to the Uri across app restarts
                    final int takeFlags = Intent.FLAG_GRANT_READ_URI_PERMISSION;
                    getContentResolver().takePersistableUriPermission(uri, takeFlags);

                    profileImageUri = uri;
                    profileImageView.setImageURI(uri);
                    Toast.makeText(this, "Image selected!", Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manage_account);

        // 1. Initialize Database Helper
        // ASSUMPTION: DatabaseHelper class is defined elsewhere
        databaseHelper = new DatabaseHelper(this);

        // 2. Initialize UI components
        greetingTextView = findViewById(R.id.greeting_text);
        nameEditText = findViewById(R.id.name_edit_text);
        emailEditText = findViewById(R.id.email_edit_text);
        passwordEditText = findViewById(R.id.password_edit_text);
        confirmPasswordEditText = findViewById(R.id.confirm_password_edit_text);
        selectImageButton = findViewById(R.id.select_image_button);
        updateButton = findViewById(R.id.update_button);
        profileImageView = findViewById(R.id.profile_image);

        // Initialize Navigation buttons

        // 3. Retrieve and Display User Data
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("USERNAME")) {
            currentUsername = intent.getStringExtra("USERNAME");
            if (currentUsername != null) {
                displayUserDetails();
            }
        }

        // 4. Set up Click Listeners

        // Select Image Button
        selectImageButton.setOnClickListener(v -> pickImageLauncher.launch("image/*"));

        // Update Button
        updateButton.setOnClickListener(v -> updateUserDetails());




        // 5. Handle System Bars (EdgeToEdge)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    /**
     * Fetches the user details from the database and displays them in the UI.
     */
    private void displayUserDetails() {
        // ACTUAL DATABASE CALL
        // Assumes a 'User' class exists with getters for username, email, and profileImageUri
        User user = databaseHelper.getUser(currentUsername);

        if (user != null) {
            greetingTextView.setText("Hi, " + user.getUsername());
            nameEditText.setText(user.getUsername());
            emailEditText.setText(user.getEmail());
            // Clear passwords fields on display for security
            passwordEditText.setText("");
            confirmPasswordEditText.setText("");

            // Display profile image if a URI is saved
            if (user.getProfileImageUri() != null && !user.getProfileImageUri().isEmpty()) {
                try {
                    Uri imageUri = Uri.parse(user.getProfileImageUri());
                    profileImageView.setImageURI(imageUri);
                } catch (Exception e) {
                    // Handle case where URI is malformed or permission is lost
                    Toast.makeText(this, "Could not load profile image.", Toast.LENGTH_SHORT).show();
                    // Optionally set a default image here: profileImageView.setImageResource(R.drawable.default_image);
                }
            }
        } else {
            Toast.makeText(this, "User details not found. Logging out.", Toast.LENGTH_LONG).show();
         }
    }

    /**
     * Validates input fields and attemp ts to update the user details in the database.
     */
    private void updateUserDetails() {
        String newName = nameEditText.getText().toString().trim();
        String newEmail = emailEditText.getText().toString().trim();
        String newPassword = passwordEditText.getText().toString().trim();
        String confirmPassword = confirmPasswordEditText.getText().toString().trim();

        // 1. Basic validation
        if (TextUtils.isEmpty(newName) || TextUtils.isEmpty(newEmail)) {
            Toast.makeText(this, "Name and email cannot be empty.", Toast.LENGTH_SHORT).show();
            return;
        }

        // 2. Password validation
        // Checks if a password was entered AND if it matches the confirmation
        if (!newPassword.isEmpty() && !newPassword.equals(confirmPassword)) {
            Toast.makeText(this, "Passwords do not match.", Toast.LENGTH_SHORT).show();
            return;
        }

        // 3. Prepare Image URI to Save
        // Prioritize the newly selected URI (if set) over the existing one
        // If profileImageUri is null, the DatabaseHelper should ideally keep the existing URI or set a default.
        String imageUriToSave = (profileImageUri != null) ? profileImageUri.toString() : null;

        // 4. Perform the Update
        // ACTUAL DATABASE CALL
        // ASSUMPTION: updateUser handles password hashing internally and updates all fields.
        int rowsAffected = databaseHelper.updateUser(currentUsername, newName, newEmail, newPassword, imageUriToSave);

        if (rowsAffected > 0) {
            Toast.makeText(this, "Account updated successfully!", Toast.LENGTH_SHORT).show();
            // Update the state variable if the username was changed
            currentUsername = newName;
            displayUserDetails(); // Reload data to show the updated greeting/fields
        } else {
            Toast.makeText(this, "Update failed. Please check your data.", Toast.LENGTH_SHORT).show();
        }
    }

    // NOTE: Your actual User and DatabaseHelper classes must be in the package
    // com.example.ecostayretreat for this code to compile and run correctly.
}