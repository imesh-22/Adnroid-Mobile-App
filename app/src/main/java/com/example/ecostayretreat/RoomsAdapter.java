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

public class RoomsAdapter extends RecyclerView.Adapter<RoomsAdapter.RoomViewHolder> {

    private final Context context;
    private List<Room> roomList;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onUpdateClick(Room room);
        void onDeleteClick(Room room);
    }

    public RoomsAdapter(Context context, List<Room> roomList, OnItemClickListener listener) {
        this.context = context;
        this.roomList = roomList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.room_item, parent, false);
        return new RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        Room currentRoom = roomList.get(position);
        holder.bind(currentRoom);

        holder.updateButton.setOnClickListener(v -> listener.onUpdateClick(currentRoom));
        holder.deleteButton.setOnClickListener(v -> listener.onDeleteClick(currentRoom));
    }

    @Override
    public int getItemCount() {
        return roomList.size();
    }

    public void setRoomList(List<Room> newRoomList) {
        this.roomList = newRoomList;
        notifyDataSetChanged();
    }

    static class RoomViewHolder extends RecyclerView.ViewHolder {
        ImageView roomImage;
        TextView roomTitle;
        TextView roomPrice;
        Button updateButton;
        Button deleteButton;

        public RoomViewHolder(@NonNull View itemView) {
            super(itemView);
            roomImage = itemView.findViewById(R.id.room_image);
            roomTitle = itemView.findViewById(R.id.room_title);
            roomPrice = itemView.findViewById(R.id.room_price);
            updateButton = itemView.findViewById(R.id.update_button);
            deleteButton = itemView.findViewById(R.id.delete_button);
        }

        public void bind(Room room) {
            roomTitle.setText(room.getName());
            roomPrice.setText(String.format("%,.2fLKR", room.getPrice()));
            // Load image from URI
            if (room.getImageUri() != null && !room.getImageUri().isEmpty()) {
                try {
                    roomImage.setImageURI(Uri.parse(room.getImageUri()));
                } catch (Exception e) {
                    // Fallback to a default image if URI is invalid
                    roomImage.setImageResource(R.drawable.none);
                }
            } else {
                // Fallback to a default image if no URI is provided
                roomImage.setImageResource(R.drawable.none);
            }
        }
    }
}