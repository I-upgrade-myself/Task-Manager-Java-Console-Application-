package com.example.main.service;

import com.example.main.model.Task;
import com.example.main.model.TaskStatus;
import com.example.main.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TaskServiceImplTest {

    private TaskRepository repository;
    private TaskServiceImpl taskService;

    @BeforeEach
    void setup() {
        repository = Mockito.mock(TaskRepository.class);
        when(repository.loadTasks()).thenReturn(List.of()); // empty database
        taskService = new TaskServiceImpl(repository);
    }

    @Test
    void testAddTask() {
        Task task = new Task("Test", "Description", TaskStatus.NEW);
        taskService.addTask(task);

        List<Task> all = taskService.getAllTasks();
        assertEquals(1, all.size());
        assertEquals("Test", all.get(0).getTitle());
        verify(repository, times(1)).saveTasks(any());
    }

    @Test
    void testEditTaskSuccess() {
        Task task = new Task("Task", "Description", TaskStatus.NEW);
        taskService.addTask(task);

        Task updated = new Task("Updated", "New description", TaskStatus.DONE);
        boolean result = taskService.editTask(1, updated);

        assertTrue(result);
        Task edited = taskService.getTaskById(1);
        assertEquals("Updated", edited.getTitle());
    }

    @Test
    void testDeleteTask() {
        Task task = new Task("Delete Me", "Description", TaskStatus.NEW);
        taskService.addTask(task);

        boolean deleted = taskService.deleteTask(1);
        assertTrue(deleted);
        assertNull(taskService.getTaskById(1));
    }

    @Test
    void testFindByStatus() {
        taskService.addTask(new Task("One", "Desc", TaskStatus.NEW));
        taskService.addTask(new Task("Two", "Desc", TaskStatus.DONE));

        List<Task> doneTasks = taskService.findByStatus(TaskStatus.DONE);
        assertEquals(1, doneTasks.size());
    }
}
