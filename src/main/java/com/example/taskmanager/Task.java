package com.example.taskmanager;

public class Task {

    private final long id;
    private String title;
    private String description;
    private boolean completed;

    public Task(long id, String title, String description) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }

        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = false;
    
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setTitle(String title) {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title;
        
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

}