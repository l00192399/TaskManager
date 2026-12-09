package com.example.taskmanager;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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
            Model model) {

        try {
            taskService.createTask(title, description);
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
            Model model) {

        try {
            taskService.updateTask(id, title, description);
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

    private String showError(Model model, String error) {
        model.addAttribute("error", error);
        model.addAttribute("tasks", taskService.getAllTasks());
        return "tasks";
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

}