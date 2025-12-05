package com.example.ecostayretreat;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class UserActivitiesAdapter extends RecyclerView.Adapter<UserActivitiesAdapter.ActivityViewHolder> {

    private final Context context;
    private List<Activity> activityList;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onViewClick(Activity activity);
    }

    public UserActivitiesAdapter(Context context, List<Activity> activityList, OnItemClickListener listener) {
        this.context = context;
        this.activityList = activityList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ActivityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // The layout file reference is now user_activity_item
        View view = LayoutInflater.from(context).inflate(R.layout.user_activity_item, parent, false);
        return new ActivityViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ActivityViewHolder holder, int position) {
        Activity currentActivity = activityList.get(position);
        holder.bind(currentActivity);

        holder.viewButton.setOnClickListener(v -> listener.onViewClick(currentActivity));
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
        TextView activityStatus;
        Button viewButton;

        public ActivityViewHolder(@NonNull View itemView) {
            super(itemView);
            activityImage = itemView.findViewById(R.id.activity_image);
            activityTitle = itemView.findViewById(R.id.activity_title);
            activityPrice = itemView.findViewById(R.id.activity_price);
            activityStatus = itemView.findViewById(R.id.activity_status);
            viewButton = itemView.findViewById(R.id.view_button);
        }

        public void bind(Activity activity) {
            activityTitle.setText(activity.getName());
            activityPrice.setText(String.format("%,.2f LKR", activity.getPrice()));

            if (activity.getAvailability() > 0) {
                activityStatus.setText("Available");
                activityStatus.setTextColor(itemView.getContext().getResources().getColor(android.R.color.holo_green_dark));
                viewButton.setVisibility(View.VISIBLE);
            } else {
                activityStatus.setText("Sold Out");
                activityStatus.setTextColor(itemView.getContext().getResources().getColor(android.R.color.holo_red_dark));
                viewButton.setVisibility(View.GONE);
            }

            if (activity.getImageUri() != null && !activity.getImageUri().isEmpty()) {
                try {
                    activityImage.setImageURI(Uri.parse(activity.getImageUri()));
                } catch (Exception e) {
                    activityImage.setImageResource(R.drawable.none);
                }
            } else {
                activityImage.setImageResource(R.drawable.none);
            }
        }
    }
}