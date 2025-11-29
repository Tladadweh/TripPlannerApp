package com.example.tripplannerapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tripplannerapp.R;
import com.example.tripplannerapp.model.TripTask;

import java.util.ArrayList;

public class TripTaskAdapter extends RecyclerView.Adapter<TripTaskAdapter.TripViewHolder> {

    public interface OnItemListener {
        void onItemClick(int position);
        void onItemLongClick(int position);
    }

    private ArrayList<TripTask> tasks;
    private OnItemListener listener;

    public TripTaskAdapter(ArrayList<TripTask> tasks, OnItemListener listener) {
        this.tasks = tasks;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_trip_task, parent, false);
        return new TripViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        TripTask task = tasks.get(position);

        holder.tvTripName.setText(task.getTripName());
        holder.tvTitle.setText(task.getTitle());
        holder.tvDate.setText(task.getDate());

        if (task.isHighPriority()) {
            holder.tvPriority.setText("High");
            holder.tvPriority.setTextColor(0xFFD32F2F);
        } else {
            holder.tvPriority.setText("Normal");
            holder.tvPriority.setTextColor(0xFF388E3C);
        }

        String type = task.getType();
        if (type != null) {
            if (type.equalsIgnoreCase("Transport")) {
                holder.imgType.setImageResource(android.R.drawable.ic_menu_mylocation);
            } else if (type.equalsIgnoreCase("Stay")) {
                holder.imgType.setImageResource(android.R.drawable.ic_menu_week);
            } else if (type.equalsIgnoreCase("Activity")) {
                holder.imgType.setImageResource(android.R.drawable.ic_menu_compass);
            } else if (type.equalsIgnoreCase("Packing")) {
                holder.imgType.setImageResource(android.R.drawable.ic_menu_agenda);
            } else {
                holder.imgType.setImageResource(android.R.drawable.ic_menu_agenda);
            }
        } else {
            holder.imgType.setImageResource(android.R.drawable.ic_menu_agenda);
        }
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    public void updateList(ArrayList<TripTask> newTasks) {
        this.tasks = newTasks;
        notifyDataSetChanged();
    }

    class TripViewHolder extends RecyclerView.ViewHolder {

        TextView tvTripName;
        TextView tvTitle;
        TextView tvDate;
        TextView tvPriority;
        ImageView imgType;

        TripViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTripName = itemView.findViewById(R.id.tvTripName);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvPriority = itemView.findViewById(R.id.tvPriority);
            imgType = itemView.findViewById(R.id.imgType);

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    int pos = getAdapterPosition();
                    if (pos != RecyclerView.NO_POSITION) {
                        listener.onItemClick(pos);
                    }
                }
            });

            itemView.setOnLongClickListener(v -> {
                if (listener != null) {
                    int pos = getAdapterPosition();
                    if (pos != RecyclerView.NO_POSITION) {
                        listener.onItemLongClick(pos);
                    }
                }
                return true;
            });
        }
    }
}
