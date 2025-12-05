package com.example.ecostayretreat;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton; // Make sure to import ImageButton
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class AdminUsersActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private RecyclerView usersRecyclerView;
    private UserAdapter userAdapter;
    private List<User> userList;

    // Declare the ImageButton


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_users);

        dbHelper = new DatabaseHelper(this);
        usersRecyclerView = findViewById(R.id.users_recycler_view);

        // Set up the RecyclerView with a vertical layout manager
        usersRecyclerView.setLayoutManager(new LinearLayoutManager(this));


    }

    @Override
    protected void onResume() {
        super.onResume();
        // Load the list of users every time the activity is resumed
        loadUsers();
    }

    private void loadUsers() {
        // Fetch all users from the database using the new method
        userList = dbHelper.getAllUsers();
        // Create a new adapter and set it on the RecyclerView
        userAdapter = new UserAdapter(userList);
        usersRecyclerView.setAdapter(userAdapter);
    }

    private void deleteUser(int userId, int position) {
        // Call the delete method from the database helper
        int rowsAffected = dbHelper.deleteUser(userId);
        if (rowsAffected > 0) {
            Toast.makeText(this, "User deleted successfully", Toast.LENGTH_SHORT).show();
            // Remove the user from the local list and update the adapter
            userList.remove(position);
            userAdapter.notifyItemRemoved(position);
            userAdapter.notifyItemRangeChanged(position, userList.size());
        } else {
            Toast.makeText(this, "Failed to delete user", Toast.LENGTH_SHORT).show();
        }
    }

    // New inner class for RecyclerView Adapter
    private class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

        private final List<User> userList;

        public UserAdapter(List<User> userList) {
            this.userList = userList;
        }

        @NonNull
        @Override
        public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.user_card_item, parent, false);
            return new UserViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
            User user = userList.get(position);
            holder.userName.setText(user.getUsername());
            // TODO: Handle image loading from URI if the user has a profile picture
            // if (user.getProfileImageUri() != null && !user.getProfileImageUri().isEmpty()) {
            //      holder.userImage.setImageURI(Uri.parse(user.getProfileImageUri()));
            // }

            // Set up click listener for the delete button
            holder.deleteButton.setOnClickListener(v -> {
                int userIdToDelete = userList.get(holder.getAdapterPosition()).getId();
                deleteUser(userIdToDelete, holder.getAdapterPosition());
            });

            // Set up click listener for the update button (functionality to be implemented)
            holder.updateButton.setOnClickListener(v -> {
                Toast.makeText(AdminUsersActivity.this, "Update button clicked for " + user.getUsername(), Toast.LENGTH_SHORT).show();
            });
        }

        @Override
        public int getItemCount() {
            return userList.size();
        }

        // ViewHolder class to hold the views for each list item
        public class UserViewHolder extends RecyclerView.ViewHolder {
            TextView userName;
            Button updateButton;
            Button deleteButton;
            CircleImageView userImage;

            public UserViewHolder(@NonNull View itemView) {
                super(itemView);
                userName = itemView.findViewById(R.id.user_name_card);
                updateButton = itemView.findViewById(R.id.update_button_card);
                deleteButton = itemView.findViewById(R.id.delete_button_card);
                userImage = itemView.findViewById(R.id.user_image_card);
            }
        }
    }
}