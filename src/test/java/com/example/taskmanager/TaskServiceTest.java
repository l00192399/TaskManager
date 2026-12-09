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

    @Test
    void testUpdateTask() {
        TaskService service = new TaskService();
        Task task = service.createTask("Study", "");

        service.updateTask(task.getId(), "Study Java", "Revise JUnit");

        assertEquals("Study Java", task.getTitle());
        assertEquals("Revise JUnit", task.getDescription());
    }

    @Test
    void testDeleteTask() {
        TaskService service = new TaskService();
        Task task = service.createTask("Study", "");

        service.deleteTask(task.getId());

        assertTrue(service.getAllTasks().isEmpty());
    }

    @Test
    void testInvalidUpdate() {
        TaskService service = new TaskService();
        Task task = service.createTask("Study", "");

        assertThrows(IllegalArgumentException.class,
                () -> service.updateTask(task.getId(), "", ""));

        assertEquals("Study", task.getTitle());
    }

    @Test
    void testUpdateNonExistingTask() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class,
                () -> service.updateTask(999, "Study", ""));
    }

    @Test
    void testDeleteNonExistingTask() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class,
                () -> service.deleteTask(999));
    }

    @Test
    void testTaskStatusChange() {
        TaskService service = new TaskService();
        Task task = service.createTask("Study", "");

        service.setTaskCompleted(task.getId(), true);
        assertTrue(task.isCompleted());

        service.setTaskCompleted(task.getId(), false);
        assertFalse(task.isCompleted());
    }

    @Test
    void testStatusChangeForNonExistingTask() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class,
                () -> service.setTaskCompleted(999, true));
    }

}