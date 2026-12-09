package com.example.taskmanager;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {

    private final List<Task> tasks = new ArrayList<>();
    private long nextId = 1;

    public synchronized Task createTask(String title, String description) {
        Task task = new Task(nextId, title, description);
        tasks.add(task);
        nextId++;
        return task;
    }

    public synchronized List<Task> getAllTasks() {
        return List.copyOf(tasks);
    }

    public synchronized Task getTaskById(long id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));
    }

    public synchronized void updateTask(long id, String title, String description) {
        Task task = getTaskById(id);
        task.setTitle(title);
        task.setDescription(description);
    }

    public synchronized void deleteTask(long id) {
        Task task = getTaskById(id);
        tasks.remove(task);
    }

    public synchronized void setTaskCompleted(long id, boolean completed) {
        Task task = getTaskById(id);
        task.setCompleted(completed);
    }
}