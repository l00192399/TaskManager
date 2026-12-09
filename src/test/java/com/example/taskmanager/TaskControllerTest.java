package com.example.taskmanager;

import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;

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
                controller.createTask("Study", "", new ExtendedModelMap()));

        assertEquals(1, service.getAllTasks().size());
    }

    @Test
    void testInvalidTask() {
        TaskService service = new TaskService();
        TaskController controller = new TaskController(service);
        ExtendedModelMap model = new ExtendedModelMap();

        assertEquals("tasks", controller.createTask("", "", model));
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
                        "Revision", new ExtendedModelMap()));

        assertEquals("Study Java", task.getTitle());
        assertEquals("Revision", task.getDescription());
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
                controller.updateTask(task.getId(), "", "", model));

        assertEquals("Title cannot be empty", model.get("error"));
        assertEquals("Study", task.getTitle());
    }

    @Test
    void testUpdateNonExistingTask() {
        TaskController controller = new TaskController(new TaskService());
        ExtendedModelMap model = new ExtendedModelMap();

        assertEquals("tasks",
                controller.updateTask(999, "Study", "", model));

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

}