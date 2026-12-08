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
        ExtendedModelMap model = new ExtendedModelMap();

        assertEquals("redirect:/tasks",
                controller.createTask("Study", "", model));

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
}