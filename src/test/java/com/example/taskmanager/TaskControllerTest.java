package com.example.taskmanager;

import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TaskControllerTest {

    @Test
    void testShowTasks() {
        TaskService service = new TaskService();
        service.createTask("Study", "");

        TaskController controller = new TaskController(service);
        ExtendedModelMap model = new ExtendedModelMap();

        assertEquals("tasks", controller.showTasks(model));
        assertEquals(service.getAllTasks(), model.get("tasks"));
    }

    @Test
    void testCreateTask() {
        TaskService service = new TaskService();
        TaskController controller = new TaskController(service);

        assertEquals("redirect:/tasks",
                controller.createTask("Study", "", "HIGH",
                        "2027-01-15", new ExtendedModelMap()));

        Task task = service.getAllTasks().get(0);
        assertEquals(Task.Priority.HIGH, task.getPriority());
        assertEquals(LocalDate.of(2027, 1, 15), task.getDueDate());
    }

    @Test
    void testInvalidTask() {
        TaskService service = new TaskService();
        TaskController controller = new TaskController(service);
        ExtendedModelMap model = new ExtendedModelMap();

        assertEquals("tasks",
                controller.createTask("", "", "MEDIUM", "", model));
        assertEquals("Title cannot be empty", model.get("error"));
        assertTrue(service.getAllTasks().isEmpty());
    }

    @Test
    void testUpdateTask() {
        TaskService service = new TaskService();
        Task task = service.createTask("Study", "");
        TaskController controller = new TaskController(service);

        assertEquals("redirect:/tasks",
                controller.updateTask(task.getId(), "Study Java",
                        "Revision", "LOW", "2027-02-01",
                        new ExtendedModelMap()));

        assertEquals("Study Java", task.getTitle());
        assertEquals("Revision", task.getDescription());
        assertEquals(Task.Priority.LOW, task.getPriority());
        assertEquals(LocalDate.of(2027, 2, 1), task.getDueDate());
    }

    @Test
    void testDeleteTask() {
        TaskService service = new TaskService();
        Task task = service.createTask("Study", "");
        TaskController controller = new TaskController(service);

        assertEquals("redirect:/tasks",
                controller.deleteTask(task.getId(), new ExtendedModelMap()));
        assertTrue(service.getAllTasks().isEmpty());
    }

    @Test
    void testInvalidUpdate() {
        TaskService service = new TaskService();
        Task task = service.createTask("Study", "");
        TaskController controller = new TaskController(service);
        ExtendedModelMap model = new ExtendedModelMap();

        assertEquals("tasks",
                controller.updateTask(task.getId(), "", "",
                        "MEDIUM", "", model));

        assertEquals("Title cannot be empty", model.get("error"));
        assertEquals("Study", task.getTitle());
    }

    @Test
    void testUpdateNonExistingTask() {
        TaskController controller = new TaskController(new TaskService());
        ExtendedModelMap model = new ExtendedModelMap();

        assertEquals("tasks",
                controller.updateTask(999, "Study", "",
                        "MEDIUM", "", model));
        assertEquals("Task not found", model.get("error"));
    }

    @Test
    void testDeleteNonExistingTask() {
        TaskController controller = new TaskController(new TaskService());
        ExtendedModelMap model = new ExtendedModelMap();

        assertEquals("tasks", controller.deleteTask(999, model));
        assertEquals("Task not found", model.get("error"));
    }

    @Test
    void testUpdateStatus() {
        TaskService service = new TaskService();
        Task task = service.createTask("Study", "");
        TaskController controller = new TaskController(service);

        assertEquals("redirect:/tasks",
                controller.updateStatus(task.getId(), true, new ExtendedModelMap()));
        assertTrue(task.isCompleted());

        assertEquals("redirect:/tasks",
                controller.updateStatus(task.getId(), false, new ExtendedModelMap()));
        assertFalse(task.isCompleted());
    }

    @Test
    void testUpdateInvalidTaskStatus() {
        TaskController controller = new TaskController(new TaskService());
        ExtendedModelMap model = new ExtendedModelMap();

        assertEquals("tasks", controller.updateStatus(999, true, model));
        assertEquals("Task not found", model.get("error"));
    }

    @Test
    void testInvalidPriority() {
        TaskService service = new TaskService();
        TaskController controller = new TaskController(service);
        ExtendedModelMap model = new ExtendedModelMap();

        assertEquals("tasks",
                controller.createTask("Study", "", "INVALID", "", model));
        assertEquals("Invalid priority", model.get("error"));
        assertTrue(service.getAllTasks().isEmpty());
    }

    @Test
    void testInvalidDueDate() {
        TaskService service = new TaskService();
        TaskController controller = new TaskController(service);
        ExtendedModelMap model = new ExtendedModelMap();

        assertEquals("tasks",
                controller.createTask("Study", "", "HIGH", "invalid-date", model));
        assertEquals("Invalid due date", model.get("error"));
        assertTrue(service.getAllTasks().isEmpty());
    }
}