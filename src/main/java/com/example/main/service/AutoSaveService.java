package com.example.main.service;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import com.example.main.model.Task;
import com.example.main.repository.TaskRepository;

public class AutoSaveService {
    private final TaskRepository repository;
    private final TaskService taskService;
    private final ScheduledExecutorService scheduler;

    public AutoSaveService(TaskRepository repository, TaskService taskService) {
        this.repository = repository;
        this.taskService = taskService;
        this.scheduler = Executors.newSingleThreadScheduledExecutor();
    }

    public void startAutoSave(long intervalSeconds) {
        scheduler.scheduleAtFixedRate(() -> {
            List<Task> tasks = taskService.getAllTasks();
            repository.saveTasks(tasks);
            System.out.println("[AutoSave] Tasks have been saved automatically.");
        }, intervalSeconds, intervalSeconds, TimeUnit.SECONDS);
    }

    public void stopAutoSave() {
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
        }
    }
}
