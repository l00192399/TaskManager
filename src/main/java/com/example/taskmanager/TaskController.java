package com.example.taskmanager;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public String showTasks(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        return "tasks";
    }

    @PostMapping
    public String createTask(
            @RequestParam(name = "title", defaultValue = "") String title,
            @RequestParam(name = "description", defaultValue = "") String description,
            @RequestParam(name = "priority", defaultValue = "MEDIUM") String priority,
            @RequestParam(name = "dueDate", defaultValue = "") String dueDate,
            Model model) {

        try {
            taskService.createTask(title, description,
                    parsePriority(priority), parseDueDate(dueDate));
            return "redirect:/tasks";
        } catch (IllegalArgumentException e) {
            return showError(model, e.getMessage());
        }
    }

    @PostMapping("/{id}/edit")
    public String updateTask(
            @PathVariable("id") long id,
            @RequestParam(name = "title", defaultValue = "") String title,
            @RequestParam(name = "description", defaultValue = "") String description,
            @RequestParam(name = "priority", defaultValue = "MEDIUM") String priority,
            @RequestParam(name = "dueDate", defaultValue = "") String dueDate,
            Model model) {

        try {
            taskService.updateTask(id, title, description,
                    parsePriority(priority), parseDueDate(dueDate));
            return "redirect:/tasks";
        } catch (IllegalArgumentException e) {
            return showError(model, e.getMessage());
        }
    }

    @PostMapping("/{id}/delete")
    public String deleteTask(@PathVariable("id") long id, Model model) {
        try {
            taskService.deleteTask(id);
            return "redirect:/tasks";
        } catch (IllegalArgumentException e) {
            return showError(model, e.getMessage());
        }
    }

    @PostMapping("/{id}/status")
    public String updateStatus(
            @PathVariable("id") long id,
            @RequestParam("completed") boolean completed,
            Model model) {

        try {
            taskService.setTaskCompleted(id, completed);
            return "redirect:/tasks";
        } catch (IllegalArgumentException e) {
            return showError(model, e.getMessage());
        }
    }

    private Task.Priority parsePriority(String priority) {
        try {
            return Task.Priority.valueOf(priority);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid priority");
        }
    }

    private LocalDate parseDueDate(String dueDate) {
        if (dueDate.isBlank()) {
            return null;
        }

        try {
            return LocalDate.parse(dueDate);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid due date");
        }
    }

    private String showError(Model model, String error) {
        model.addAttribute("error", error);
        model.addAttribute("tasks", taskService.getAllTasks());
        return "tasks";
    }
}