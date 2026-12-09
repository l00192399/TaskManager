package com.example.taskmanager;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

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

    @Test
    void testDefaultPriorityAndDueDate() {
        Task task = new Task(1, "Study", "");

        assertEquals(Task.Priority.MEDIUM, task.getPriority());
        assertNull(task.getDueDate());
    }

    @Test
    void testPriorityAndDueDate() {
        Task task = new Task(1, "Study", "");
        LocalDate date = LocalDate.of(2027, 1, 15);

        task.setPriority(Task.Priority.HIGH);
        task.setDueDate(date);

        assertEquals(Task.Priority.HIGH, task.getPriority());
        assertEquals(date, task.getDueDate());
    }

    @Test
    void testNullPriority() {
        Task task = new Task(1, "Study", "");

        assertThrows(IllegalArgumentException.class,
                () -> task.setPriority(null));
    }

}