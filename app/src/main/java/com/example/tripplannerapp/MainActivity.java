package com.example.tripplannerapp;



import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import com.example.tripplannerapp.R;
import com.example.tripplannerapp.activity.AddEditTaskActivity;
import com.example.tripplannerapp.activity.SummaryActivity;
import com.example.tripplannerapp.adapter.TripTaskAdapter;
import com.example.tripplannerapp.data.TaskStorage;
import com.example.tripplannerapp.model.TripTask;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_ADD_TASK = 1;
    private static final int REQUEST_EDIT_TASK = 2;
    private static final String KEY_SEARCH_TEXT = "search_text";

    private RecyclerView rvTasks;
    private EditText etSearch;
    private Button btnAddTask;
    private Button btnSummary;

    private ArrayList<TripTask> taskList = new ArrayList<>();
    private ArrayList<TripTask> filteredList = new ArrayList<>();
    private TripTaskAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvTasks = findViewById(R.id.rvTasks);
        etSearch = findViewById(R.id.etSearch);
        btnAddTask = findViewById(R.id.btnAddTask);
        btnSummary = findViewById(R.id.btnSummary);

        rvTasks.setLayoutManager(new LinearLayoutManager(this));

        taskList = TaskStorage.loadTasks(this);
        filteredList = new ArrayList<>(taskList);

        adapter = new TripTaskAdapter(filteredList, new TripTaskAdapter.OnItemListener() {
            @Override
            public void onItemClick(int position) {

                TripTask clicked = filteredList.get(position);
                int realPosition = taskList.indexOf(clicked);
                if (realPosition == -1) return;

                Intent intent = new Intent(MainActivity.this, AddEditTaskActivity.class);
                intent.putExtra("isEdit", true);
                intent.putExtra("position", realPosition);
                intent.putExtra("tripName", clicked.getTripName());
                intent.putExtra("title", clicked.getTitle());
                intent.putExtra("type", clicked.getType());
                intent.putExtra("done", clicked.isDone());
                intent.putExtra("highPriority", clicked.isHighPriority());
                intent.putExtra("date", clicked.getDate());
                intent.putExtra("note", clicked.getNote());

                startActivityForResult(intent, REQUEST_EDIT_TASK);
            }

            @Override
            public void onItemLongClick(int position) {

                TripTask clicked = filteredList.get(position);
                int realPosition = taskList.indexOf(clicked);
                if (realPosition == -1) return;

                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Delete task")
                        .setMessage("Do you want to delete this task?")
                        .setPositiveButton("Delete", (dialog, which) -> {
                            taskList.remove(realPosition);
                            String currentQuery = etSearch.getText().toString();
                            applyFilter(currentQuery);
                            TaskStorage.saveTasks(MainActivity.this, taskList);
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
            }
        });

        rvTasks.setAdapter(adapter);

        btnAddTask.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditTaskActivity.class);
            startActivityForResult(intent, REQUEST_ADD_TASK);
        });

        btnSummary.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
            startActivity(intent);
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                applyFilter(s.toString());
            }
        });

        if (savedInstanceState != null) {
            String searchText = savedInstanceState.getString(KEY_SEARCH_TEXT, "");
            etSearch.setText(searchText);
            applyFilter(searchText);
        } else {
            applyFilter("");
        }
    }

    private void applyFilter(String query) {
        String q = query.trim().toLowerCase();
        filteredList.clear();

        if (q.isEmpty()) {
            filteredList.addAll(taskList);
        } else {
            for (TripTask t : taskList) {
                String title = t.getTitle() != null ? t.getTitle().toLowerCase() : "";
                String tripName = t.getTripName() != null ? t.getTripName().toLowerCase() : "";
                if (title.contains(q) || tripName.contains(q)) {
                    filteredList.add(t);
                }
            }
        }

        adapter.updateList(new ArrayList<>(filteredList));
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode != RESULT_OK || data == null) {
            return;
        }

        boolean isEdit = data.getBooleanExtra("isEdit", false);

        String tripName = data.getStringExtra("tripName");
        String title = data.getStringExtra("title");
        String type = data.getStringExtra("type");
        boolean done = data.getBooleanExtra("done", false);
        boolean highPriority = data.getBooleanExtra("highPriority", false);
        String date = data.getStringExtra("date");
        String note = data.getStringExtra("note");

        if (requestCode == REQUEST_ADD_TASK && !isEdit) {
            TripTask newTask = new TripTask(tripName, title, type, done, highPriority, date, note);
            taskList.add(newTask);
            String currentQuery = etSearch.getText().toString();
            applyFilter(currentQuery);
            TaskStorage.saveTasks(this, taskList);

        } else if (requestCode == REQUEST_EDIT_TASK && isEdit) {
            int position = data.getIntExtra("position", -1);
            if (position >= 0 && position < taskList.size()) {
                TripTask task = taskList.get(position);
                task.setTripName(tripName);
                task.setTitle(title);
                task.setType(type);
                task.setDone(done);
                task.setHighPriority(highPriority);
                task.setDate(date);
                task.setNote(note);

                String currentQuery = etSearch.getText().toString();
                applyFilter(currentQuery);
                TaskStorage.saveTasks(this, taskList);
            }
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        TaskStorage.saveTasks(this, taskList);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_SEARCH_TEXT, etSearch.getText().toString());
    }
}

