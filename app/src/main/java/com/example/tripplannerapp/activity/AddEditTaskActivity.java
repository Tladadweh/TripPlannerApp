package com.example.tripplannerapp.activity;



import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;

import com.example.tripplannerapp.R;

import java.util.Calendar;

public class AddEditTaskActivity extends AppCompatActivity {

    private EditText etTripName, etTitle, etNote;
    private RadioGroup rgType;
    private RadioButton rbTransport, rbStay, rbActivity, rbPacking;
    private CheckBox cbDone;
    private Switch swHighPriority;
    private TextView tvDate;
    private Button btnPickDate, btnSave, btnCancel;
    private TextView tvFormTitle;


    private boolean isEditMode = false;
    private int editPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_task);

        etTripName = findViewById(R.id.etTripName);
        etTitle = findViewById(R.id.etTitle);
        etNote = findViewById(R.id.etNote);

        rgType = findViewById(R.id.rgType);
        rbTransport = findViewById(R.id.rbTransport);
        rbStay = findViewById(R.id.rbStay);
        rbActivity = findViewById(R.id.rbActivity);
        rbPacking = findViewById(R.id.rbPacking);

        cbDone = findViewById(R.id.cbDone);
        swHighPriority = findViewById(R.id.swHighPriority);

        tvDate = findViewById(R.id.tvDate);
        btnPickDate = findViewById(R.id.btnPickDate);
        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);
        tvFormTitle = findViewById(R.id.tvFormTitle);


        Intent intent = getIntent();
        if (intent != null) {
            isEditMode = intent.getBooleanExtra("isEdit", false);
            if (isEditMode) {
                setTitle("Edit Task");
                tvFormTitle.setText("Edit task");
                editPosition = intent.getIntExtra("position", -1);

                String tripName = intent.getStringExtra("tripName");
                String title = intent.getStringExtra("title");
                String type = intent.getStringExtra("type");
                boolean done = intent.getBooleanExtra("done", false);
                boolean highPriority = intent.getBooleanExtra("highPriority", false);
                String date = intent.getStringExtra("date");
                String note = intent.getStringExtra("note");

                if (tripName != null) etTripName.setText(tripName);
                if (title != null) etTitle.setText(title);
                if (note != null) etNote.setText(note);

                if ("Transport".equalsIgnoreCase(type)) {
                    rbTransport.setChecked(true);
                } else if ("Stay".equalsIgnoreCase(type)) {
                    rbStay.setChecked(true);
                } else if ("Activity".equalsIgnoreCase(type)) {
                    rbActivity.setChecked(true);
                } else if ("Packing".equalsIgnoreCase(type)) {
                    rbPacking.setChecked(true);
                } else {
                    rbTransport.setChecked(true);
                }

                cbDone.setChecked(done);
                swHighPriority.setChecked(highPriority);

                if (date != null && !date.isEmpty()) {
                    tvDate.setText(date);
                }

            } else {
                setTitle("Add Task");
                tvFormTitle.setText("Add task");

                rbTransport.setChecked(true);
            }
        }

        btnPickDate.setOnClickListener(v -> showDatePicker());
        btnSave.setOnClickListener(v -> saveTask());
        btnCancel.setOnClickListener(v -> finish());
    }

    private void showDatePicker() {
        Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, y, m, d) -> {
                    String dateText = y + "-" + (m + 1) + "-" + d;
                    tvDate.setText(dateText);
                },
                year, month, day
        );
        dialog.show();
    }

    private void saveTask() {
        String tripName = etTripName.getText().toString().trim();
        String title = etTitle.getText().toString().trim();

        if (tripName.isEmpty()) {
            etTripName.setError("Required");
            etTripName.requestFocus();
            return;
        }

        if (title.isEmpty()) {
            etTitle.setError("Required");
            etTitle.requestFocus();
            return;
        }

        String type = "Other";
        int selectedId = rgType.getCheckedRadioButtonId();
        if (selectedId == R.id.rbTransport) {
            type = "Transport";
        } else if (selectedId == R.id.rbStay) {
            type = "Stay";
        } else if (selectedId == R.id.rbActivity) {
            type = "Activity";
        } else if (selectedId == R.id.rbPacking) {
            type = "Packing";
        }

        boolean done = cbDone.isChecked();
        boolean highPriority = swHighPriority.isChecked();

        String date = tvDate.getText().toString();
        if (date.equals("No date selected")) {
            date = "";
        }

        String note = etNote.getText().toString().trim();

        Intent data = new Intent();
        data.putExtra("isEdit", isEditMode);
        data.putExtra("tripName", tripName);
        data.putExtra("title", title);
        data.putExtra("type", type);
        data.putExtra("done", done);
        data.putExtra("highPriority", highPriority);
        data.putExtra("date", date);
        data.putExtra("note", note);

        if (isEditMode) {
            data.putExtra("position", editPosition);
        }

        setResult(RESULT_OK, data);
        finish();
    }
}
