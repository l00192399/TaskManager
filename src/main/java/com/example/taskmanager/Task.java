package com.example.taskmanager;

import java.time.LocalDate;

public class Task {

    public enum Priority {
        LOW, MEDIUM, HIGH
    }

    private final long id;
    private String title;
    private String description;
    private boolean completed;
    private Priority priority;
    private LocalDate dueDate;

    public Task(long id, String title, String description) {
        this(id, title, description, Priority.MEDIUM, null);
    }

    public Task(long id, String title, String description,
                Priority priority, LocalDate dueDate) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }

        this.id = id;
        setTitle(title);
        this.description = description;
        this.completed = false;
        setPriority(priority);
        this.dueDate = dueDate;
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

    public Priority getPriority() {
        return priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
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

    public void setPriority(Priority priority) {
        if (priority == null) {
            throw new IllegalArgumentException("Priority is required");
        }
        this.priority = priority;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}