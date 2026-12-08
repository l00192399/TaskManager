package com.example.taskmanager;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    @Test
    void testCreateTask() {
        Task task = new Task(1, "Study", "Study DevOps");

        assertEquals(1, task.getId());
        assertEquals("Study", task.getTitle());
        assertEquals("Study DevOps", task.getDescription());
        assertFalse(task.isCompleted());
    }

    @Test
    void testUpdateTitle() {
        Task task = new Task(1, "Study", "");
        task.setTitle("Study Java");

        assertEquals("Study Java", task.getTitle());
    }

    @Test
    void testUpdateDescription() {
        Task task = new Task(1, "Study", "");
        task.setDescription("Revise JUnit");

        assertEquals("Revise JUnit", task.getDescription());
    }

    @Test
    void testCompleteTask() {
        Task task = new Task(1, "Study", "");
        task.setCompleted(true);

        assertTrue(task.isCompleted());
    }

    @Test
    void testInvalidId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task(0, "Study", ""));
    }

    @Test
    void testEmptyTitle() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task(1, "", ""));
    }

    @Test
    void testInvalidTitleUpdate() {
        Task task = new Task(1, "Study", "");

        assertThrows(IllegalArgumentException.class,
                () -> task.setTitle(""));
    }
}