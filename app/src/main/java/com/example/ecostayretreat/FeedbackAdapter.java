package com.example.ecostayretreat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FeedbackAdapter extends RecyclerView.Adapter<FeedbackAdapter.FeedbackViewHolder> {

    private List<Feedback> feedbackList;
    private OnFeedbackDeleteListener deleteListener;

    public FeedbackAdapter(List<Feedback> feedbackList, OnFeedbackDeleteListener deleteListener) {
        this.feedbackList = feedbackList;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public FeedbackViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.feedback_list_item, parent, false);
        return new FeedbackViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FeedbackViewHolder holder, int position) {
        Feedback feedback = feedbackList.get(position);
        holder.subjectTextView.setText(feedback.getSubject());
        holder.descriptionTextView.setText(feedback.getDescription());
        holder.ratingTextView.setText(feedback.getRating() + "/5");
        holder.dateTextView.setText(feedback.getDate());

        holder.deleteButton.setOnClickListener(v -> {
            if (deleteListener != null) {
                deleteListener.onFeedbackDelete(feedback.getFeedbackId(), position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return feedbackList.size();
    }

    // Method to remove an item from the list
    public void removeItem(int position) {
        feedbackList.remove(position);
        notifyItemRemoved(position);
    }

    public static class FeedbackViewHolder extends RecyclerView.ViewHolder {
        TextView subjectTextView;
        TextView descriptionTextView;
        TextView ratingTextView;
        TextView dateTextView;
        ImageButton deleteButton;

        public FeedbackViewHolder(@NonNull View itemView) {
            super(itemView);
            subjectTextView = itemView.findViewById(R.id.feedback_subject);
            descriptionTextView = itemView.findViewById(R.id.feedback_description);
            ratingTextView = itemView.findViewById(R.id.feedback_rating);
            dateTextView = itemView.findViewById(R.id.feedback_date);
            deleteButton = itemView.findViewById(R.id.delete_button);
        }
    }

    public interface OnFeedbackDeleteListener {
        void onFeedbackDelete(int feedbackId, int position);
    }
}