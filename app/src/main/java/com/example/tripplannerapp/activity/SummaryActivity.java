package com.example.tripplannerapp.activity;


import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.example.tripplannerapp.R;
import com.example.tripplannerapp.data.TaskStorage;
import com.example.tripplannerapp.model.TripTask;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class SummaryActivity extends AppCompatActivity {

    private TextView tvTotalTasksValue;
    private TextView tvCompletedValue;
    private TextView tvPendingValue;
    private TextView tvHighPriorityValue;
    private TextView tvNormalPriorityValue;
    private TextView tvTripsCountValue;
    private TextView tvTripsBreakdown;
    private Button btnBackHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        tvTotalTasksValue = findViewById(R.id.tvTotalTasksValue);
        tvCompletedValue = findViewById(R.id.tvCompletedValue);
        tvPendingValue = findViewById(R.id.tvPendingValue);
        tvHighPriorityValue = findViewById(R.id.tvHighPriorityValue);
        tvNormalPriorityValue = findViewById(R.id.tvNormalPriorityValue);
        tvTripsCountValue = findViewById(R.id.tvTripsCountValue);
        tvTripsBreakdown = findViewById(R.id.tvTripsBreakdown);
        btnBackHome = findViewById(R.id.btnBackHome);

        ArrayList<TripTask> tasks = TaskStorage.loadTasks(this);

        int total = tasks.size();
        int completed = 0;
        int pending = 0;
        int highPriority = 0;
        int normalPriority = 0;

        Map<String, Integer> tripsMap = new LinkedHashMap<>();

        for (TripTask t : tasks) {
            if (t.isDone()) {
                completed++;
            } else {
                pending++;
            }

            if (t.isHighPriority()) {
                highPriority++;
            } else {
                normalPriority++;
            }

            String tripName = t.getTripName();
            if (tripName == null || tripName.trim().isEmpty()) {
                tripName = "Unknown trip";
            }

            Integer old = tripsMap.get(tripName);
            if (old == null) {
                tripsMap.put(tripName, 1);
            } else {
                tripsMap.put(tripName, old + 1);
            }
        }

        int differentTrips = tripsMap.size();

        tvTotalTasksValue.setText("Total tasks: " + total);
        tvCompletedValue.setText("Completed: " + completed);
        tvPendingValue.setText("Not completed: " + pending);

        tvHighPriorityValue.setText("High priority: " + highPriority);
        tvNormalPriorityValue.setText("Normal priority: " + normalPriority);

        tvTripsCountValue.setText("Different trips: " + differentTrips);

        if (differentTrips == 0) {
            tvTripsBreakdown.setText("No trips yet");
        } else {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Integer> entry : tripsMap.entrySet()) {
                sb.append("• ")
                        .append(entry.getKey())
                        .append(": ")
                        .append(entry.getValue())
                        .append(" tasks")
                        .append("\n");
            }
            tvTripsBreakdown.setText(sb.toString().trim());
        }

        btnBackHome.setOnClickListener(v -> {
            finish();
        });

    }
}
