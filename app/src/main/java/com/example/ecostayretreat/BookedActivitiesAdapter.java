package com.example.ecostayretreat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import de.hdodenhof.circleimageview.CircleImageView;

public class BookedActivitiesAdapter extends RecyclerView.Adapter<BookedActivitiesAdapter.BookedActivityViewHolder> {

    private List<BookedActivity> bookedActivities;

    public BookedActivitiesAdapter(List<BookedActivity> bookedActivities) {
        this.bookedActivities = bookedActivities;
    }

    @NonNull
    @Override
    public BookedActivityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // The layout file name is changed here
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.admin_item_booked_activity, parent, false);
        return new BookedActivityViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookedActivityViewHolder holder, int position) {
        BookedActivity currentActivity = bookedActivities.get(position);
        holder.bind(currentActivity);
    }

    @Override
    public int getItemCount() {
        return bookedActivities.size();
    }

    static class BookedActivityViewHolder extends RecyclerView.ViewHolder {
        CircleImageView activityImage;
        TextView activityTitle;
        TextView bookedBy;
        TextView bookIdDate;
        TextView status;

        BookedActivityViewHolder(@NonNull View itemView) {
            super(itemView);
            activityImage = itemView.findViewById(R.id.activity_image);
            activityTitle = itemView.findViewById(R.id.activity_title);
            bookedBy = itemView.findViewById(R.id.booked_by);
            bookIdDate = itemView.findViewById(R.id.book_id_date);
            status = itemView.findViewById(R.id.status);
        }

        void bind(BookedActivity activity) {
            activityImage.setImageResource(activity.getImageResource());
            activityTitle.setText(activity.getTitle());
            bookedBy.setText("Booked By - " + activity.getBookedBy());
            bookIdDate.setText("Book ID - " + activity.getBookId() + " | Date - " + activity.getDate());
            status.setText(activity.getStatus());
        }
    }
}