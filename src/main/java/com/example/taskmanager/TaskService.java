package com.example.taskmanager;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

@Service
public class TaskService {

    private final List<Task> tasks = new ArrayList<>();
    private long nextId = 1;

    public synchronized Task createTask(String title, String description) {
        return createTask(title, description, Task.Priority.MEDIUM, null);
    }

    public synchronized Task createTask(String title, String description,
                                        Task.Priority priority, LocalDate dueDate) {
        Task task = new Task(nextId, title, description, priority, dueDate);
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

    public synchronized void updateTask(long id, String title, String description,
                                        Task.Priority priority, LocalDate dueDate) {
        Task task = getTaskById(id);

        if (priority == null) {
            throw new IllegalArgumentException("Priority is required");
        }

        task.setTitle(title);
        task.setDescription(description);
        task.setPriority(priority);
        task.setDueDate(dueDate);
    }

    public synchronized void deleteTask(long id) {
        tasks.remove(getTaskById(id));
    }

    public synchronized void setTaskCompleted(long id, boolean completed) {
        getTaskById(id).setCompleted(completed);
    }
}