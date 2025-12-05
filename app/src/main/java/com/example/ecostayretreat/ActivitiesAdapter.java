package com.example.ecostayretreat;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ActivitiesAdapter extends RecyclerView.Adapter<ActivitiesAdapter.ActivityViewHolder> {

    private final Context context;
    private List<Activity> activityList;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onUpdateClick(Activity activity);
        void onDeleteClick(Activity activity);
    }

    public ActivitiesAdapter(Context context, List<Activity> activityList, OnItemClickListener listener) {
        this.context = context;
        this.activityList = activityList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ActivityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.activity_item, parent, false);
        return new ActivityViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ActivityViewHolder holder, int position) {
        Activity currentActivity = activityList.get(position);
        holder.bind(currentActivity);

        holder.updateButton.setOnClickListener(v -> listener.onUpdateClick(currentActivity));
        holder.deleteButton.setOnClickListener(v -> listener.onDeleteClick(currentActivity));
    }

    @Override
    public int getItemCount() {
        return activityList != null ? activityList.size() : 0;
    }

    public void setActivityList(List<Activity> newActivityList) {
        this.activityList = newActivityList;
        notifyDataSetChanged();
    }

    static class ActivityViewHolder extends RecyclerView.ViewHolder {
        ImageView activityImage;
        TextView activityTitle;
        TextView activityPrice;
        Button updateButton;
        Button deleteButton;

        public ActivityViewHolder(@NonNull View itemView) {
            super(itemView);
            activityImage = itemView.findViewById(R.id.activity_image);
            activityTitle = itemView.findViewById(R.id.activity_title);
            activityPrice = itemView.findViewById(R.id.activity_price);
            updateButton = itemView.findViewById(R.id.update_button);
            deleteButton = itemView.findViewById(R.id.delete_button);
        }

        public void bind(Activity activity) {
            activityTitle.setText(activity.getName());
            activityPrice.setText(String.format("%,.2fLKR", activity.getPrice()));
            // Load image from URI
            if (activity.getImageUri() != null && !activity.getImageUri().isEmpty()) {
                try {
                    activityImage.setImageURI(Uri.parse(activity.getImageUri()));
                } catch (Exception e) {
                    // Fallback to a default image if URI is invalid
                    activityImage.setImageResource(R.drawable.none);
                }
            } else {
                // Fallback to a default image if no URI is provided
                activityImage.setImageResource(R.drawable.none);
            }
        }
    }
}