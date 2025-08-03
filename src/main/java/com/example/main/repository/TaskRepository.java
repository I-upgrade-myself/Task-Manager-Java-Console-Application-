package com.example.main.repository;


import java.util.List;

import com.example.main.model.Task;

public interface TaskRepository {
    void saveTasks(List<Task> tasks);
    List<Task> loadTasks();
}