package com.example.tripplannerapp.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.tripplannerapp.model.TripTask;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class TaskStorage {

    private static final String PREFS_NAME = "trip_prefs";
    private static final String KEY_TASKS_JSON = "tasks_json";


    public static void saveTasks(Context context, ArrayList<TripTask> taskList) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        JSONArray jsonArray = new JSONArray();

        for (TripTask t : taskList) {
            try {
                JSONObject obj = new JSONObject();
                obj.put("tripName", t.getTripName());
                obj.put("title", t.getTitle());
                obj.put("type", t.getType());
                obj.put("done", t.isDone());
                obj.put("highPriority", t.isHighPriority());
                obj.put("date", t.getDate());
                obj.put("note", t.getNote());

                jsonArray.put(obj);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        editor.putString(KEY_TASKS_JSON, jsonArray.toString());
        editor.apply();
    }

    public static ArrayList<TripTask> loadTasks(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        ArrayList<TripTask> list = new ArrayList<>();

        String json = prefs.getString(KEY_TASKS_JSON, null);
        if (json == null || json.isEmpty()) {
            return list;
        }

        try {
            JSONArray jsonArray = new JSONArray(json);

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);

                String tripName = obj.optString("tripName", "");
                String title = obj.optString("title", "");
                String type = obj.optString("type", "");
                boolean done = obj.optBoolean("done", false);
                boolean highPriority = obj.optBoolean("highPriority", false);
                String date = obj.optString("date", "");
                String note = obj.optString("note", "");

                TripTask task = new TripTask(tripName, title, type, done, highPriority, date, note);
                list.add(task);
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }

        return list;
    }
}
