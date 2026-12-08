package com.example.taskmanager;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    @Test
    void testCreateTask() {
        TaskService service = new TaskService();
        Task task = service.createTask("Study", "Revise Java");

        assertEquals("Study", task.getTitle());
        assertEquals(1, service.getAllTasks().size());
    }

    @Test
    void testUniqueIds() {
        TaskService service = new TaskService();

        Task first = service.createTask("Task 1", "");
        Task second = service.createTask("Task 2", "");

        assertNotEquals(first.getId(), second.getId());
    }

    @Test
    void testEmptyTaskList() {
        TaskService service = new TaskService();

        assertTrue(service.getAllTasks().isEmpty());
    }

    @Test
    void testInvalidTask() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class,
                () -> service.createTask("", ""));

        assertTrue(service.getAllTasks().isEmpty());
    }
}