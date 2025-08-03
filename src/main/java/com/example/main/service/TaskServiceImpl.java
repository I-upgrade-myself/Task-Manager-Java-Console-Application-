package com.example.main.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.LoggerFactory;

import com.example.main.exception.TaskNotFoundException;
import com.example.main.model.Task;
import com.example.main.model.TaskStatus;
import com.example.main.repository.TaskRepository;

import org.slf4j.Logger;

public class TaskServiceImpl implements TaskService {
    private final TaskRepository repository;
    private static final Logger logger = LoggerFactory.getLogger(TaskServiceImpl.class);
    private final List<Task> tasks = new ArrayList<>();
    private long nextId = 1;

    public TaskServiceImpl(TaskRepository repository) {
        this.repository = repository;
        
        List<Task> loadedTasks = repository.loadTasks();
        if (loadedTasks != null) {
            tasks.addAll(loadedTasks);
            nextId = tasks.stream()
                    .mapToLong(task -> task.getId() != null ? task.getId() : 0L)
                    .max()
                    .orElse(0) + 1;
        }
    }

    @Override
    public void addTask(Task task) {
        task.setId(nextId++);
        tasks.add(task);
        repository.saveTasks(tasks);
        logger.info("Task added: {}", task);
    }

    @Override
    public boolean editTask(int id, Task updatedTask) {
        Task existing = getTaskById(id);
        if (existing == null) {
            logger.error("Edit error: Task with ID {} not found", id);
            throw new TaskNotFoundException("Task with ID " + id + " not found");
        }

        existing.setTitle(updatedTask.getTitle());
        existing.setDescription(updatedTask.getDescription());
        existing.setStatus(updatedTask.getStatus());

        repository.saveTasks(tasks);
        logger.info("Task with ID {} updated: {}", id, existing);
        return true;
    }

    @Override
    public boolean deleteTask(int id) {
        boolean removed = tasks.removeIf(t -> t.getId() == id);
        if (removed) {
            repository.saveTasks(tasks);
            logger.info("Task with ID {} deleted", id);
        } else {
            logger.error("Delete error: Task with ID {} does not exist", id);
            throw new TaskNotFoundException("Cannot delete: Task with ID " + id + " does not exist");
        }
        return removed;
    }

    @Override
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    @Override
    public Task getTaskById(int id) {
        return tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Task> findByStatus(TaskStatus status) {
        return tasks.stream()
                .filter(t -> t.getStatus() == status)
                .collect(Collectors.toList());
    }
}
