package com.example.tripplannerapp.model;

public class TripTask {
    private String tripName;
    private String title;
    private String type;
    private boolean done;
    private boolean highPriority;
    private String date;
    private String note;

    public TripTask() {
    }

    public TripTask(String tripName, String title, String type, boolean done, boolean highPriority, String date, String note) {

        this.tripName = tripName;
        this.title = title;
        this.type = type;
        this.done = done;
        this.highPriority = highPriority;
        this.date = date;
        this.note = note;
    }


    public String getTripName() {
        return tripName;
    }

    public void setTripName(String tripName) {
        this.tripName = tripName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    public boolean isHighPriority() {
        return highPriority;
    }

    public void setHighPriority(boolean highPriority) {
        this.highPriority = highPriority;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

}
