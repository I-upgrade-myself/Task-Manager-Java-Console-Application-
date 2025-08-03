package com.example.main.service;

import java.util.List;

import com.example.main.model.Task;
import com.example.main.model.TaskStatus;

public interface TaskService {
    void addTask(Task task);
    boolean editTask(int id, Task updatedTask);
    boolean deleteTask(int id);
    List<Task> getAllTasks();
    Task getTaskById(int id);
    List<Task> findByStatus(TaskStatus status);
}
