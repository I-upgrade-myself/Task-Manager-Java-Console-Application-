package com.example.main.repository;


import com.example.main.model.Task;
import com.example.main.model.TaskStatus;
import org.junit.jupiter.api.*;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JsonTaskRepositoryTest {

    private JsonTaskRepository repository;
    private final File file = new File("tasks.json");

    @BeforeEach
    void setup() {
        repository = new JsonTaskRepository();
        if (file.exists()) {
            file.delete();
        }
    }

    @Test
    void testSaveAndLoadTasks() {
        Task task = new Task("Test JSON", "Description", TaskStatus.IN_PROGRESS);
        task.setId(123L);
        repository.saveTasks(List.of(task));

        List<Task> loaded = repository.loadTasks();
        assertFalse(loaded.isEmpty());
        assertEquals("Test JSON", loaded.get(0).getTitle());
        assertEquals(123L, loaded.get(0).getId());
    }

    @AfterEach
    void cleanup() {
        if (file.exists()) file.delete();
    }
}

