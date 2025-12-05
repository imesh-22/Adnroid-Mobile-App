package com.example.ecostayretreat;

import android.content.Context;
import android.graphics.Color;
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

public class UserRoomsAdapter extends RecyclerView.Adapter<UserRoomsAdapter.UserRoomViewHolder> {

    private final Context context;
    private List<Room> roomList;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onViewClick(Room room);
    }

    public UserRoomsAdapter(Context context, List<Room> roomList, OnItemClickListener listener) {
        this.context = context;
        this.roomList = roomList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public UserRoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_room, parent, false);
        return new UserRoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserRoomViewHolder holder, int position) {
        Room currentRoom = roomList.get(position);
        holder.bind(currentRoom);

        // Check for null listener to prevent crashes
        if (listener != null) {
            holder.viewButton.setOnClickListener(v -> listener.onViewClick(currentRoom));
        }
    }

    @Override
    public int getItemCount() {
        return roomList != null ? roomList.size() : 0;
    }

    public void setRoomList(List<Room> newRoomList) {
        this.roomList = newRoomList;
        notifyDataSetChanged();
    }

    static class UserRoomViewHolder extends RecyclerView.ViewHolder {
        ImageView roomImage;
        TextView roomTitle;
        TextView roomPrice;
        TextView roomAvailability;
        Button viewButton;

        public UserRoomViewHolder(@NonNull View itemView) {
            super(itemView);
            roomImage = itemView.findViewById(R.id.room_image);
            roomTitle = itemView.findViewById(R.id.room_title);
            roomPrice = itemView.findViewById(R.id.room_price);
            roomAvailability = itemView.findViewById(R.id.room_availability);
            viewButton = itemView.findViewById(R.id.view_button);
        }

        public void bind(Room room) {
            roomTitle.setText(room.getName());
            roomPrice.setText(String.format("%,.2f LKR", room.getPrice()));

            if (room.getAvailability() > 0) {
                roomAvailability.setText("Available");
                roomAvailability.setTextColor(Color.parseColor("#4CAF50"));
                viewButton.setVisibility(View.VISIBLE);
            } else {
                roomAvailability.setText("Booked");
                roomAvailability.setTextColor(Color.parseColor("#D32F2F"));
                viewButton.setVisibility(View.GONE);
            }

            if (room.getImageUri() != null && !room.getImageUri().isEmpty()) {
                try {
                    roomImage.setImageURI(Uri.parse(room.getImageUri()));
                } catch (Exception e) {
                    // Fallback in case of a malformed URI
                    roomImage.setImageResource(R.drawable.none);
                }
            } else {
                roomImage.setImageResource(R.drawable.none);
            }
        }
    }
}