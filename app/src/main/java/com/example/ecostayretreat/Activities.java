package com.example.ecostayretreat;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Activities extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activities);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Find the "Add Activity" button by its ID
        Button addActivityButton = findViewById(R.id.add_activity_button);

        // Find the back button by its ID
        ImageButton backButton = findViewById(R.id.back_button);

        // Set an OnClickListener on the add activity button
        addActivityButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an Intent to start the AddActv activity
                Intent intent = new Intent(Activities.this, AddActivityActivity.class);
                // Start the new activity
                startActivity(intent);
            }
        });

        // Set an OnClickListener on the back button to finish the current activity
        backButton.setOnClickListener(v -> finish());
    }
}