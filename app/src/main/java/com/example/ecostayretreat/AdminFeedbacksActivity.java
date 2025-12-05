package com.example.ecostayretreat;

import android.os.Bundle;
import android.widget.ImageButton; // Import the ImageButton class
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AdminFeedbacksActivity extends AppCompatActivity implements FeedbackAdapter.OnFeedbackDeleteListener {

    private RecyclerView feedbacksRecyclerView;
    private DatabaseHelper databaseHelper;
    private FeedbackAdapter adapter;
    private List<Feedback> feedbackList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_feedbacks);



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        feedbacksRecyclerView = findViewById(R.id.feedbacks_recycler_view);
        databaseHelper = new DatabaseHelper(this);

        loadFeedbacks();
    }

    private void loadFeedbacks() {
        feedbackList = databaseHelper.getAllFeedbacks();
        adapter = new FeedbackAdapter(feedbackList, this); // Pass 'this' as the listener
        feedbacksRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        feedbacksRecyclerView.setAdapter(adapter);
    }

    @Override
    public void onFeedbackDelete(int feedbackId, int position) {
        int rowsAffected = databaseHelper.deleteFeedback(feedbackId);
        if (rowsAffected > 0) {
            adapter.removeItem(position);
            Toast.makeText(this, "Feedback deleted successfully", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Failed to delete feedback", Toast.LENGTH_SHORT).show();
        }
    }
}