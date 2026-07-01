package com.quizapp.model;

public class Quiz {
    private int id;
    private String title;
    private String description;
    private int durationMinutes;

    public Quiz(int id, String title, String description, int durationMinutes) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.durationMinutes = durationMinutes;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getDurationMinutes() { return durationMinutes; }

    @Override
    public String toString() { return title + " (" + durationMinutes + " min)"; }
}
