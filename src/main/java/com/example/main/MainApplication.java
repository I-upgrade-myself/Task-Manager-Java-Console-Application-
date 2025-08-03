package com.example.main;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.main.model.RepositoryType;
import com.example.main.model.Task;
import com.example.main.model.TaskStatus;
import com.example.main.repository.CsvTaskRepository;
import com.example.main.repository.JsonTaskRepository;
import com.example.main.repository.RepositoryStrategyFactory;
import com.example.main.repository.TaskRepository;
import com.example.main.service.AutoSaveService;
import com.example.main.service.TaskService;
import com.example.main.service.TaskServiceImpl;
import com.example.main.ui.ConsoleUI;

@SpringBootApplication
public class MainApplication {

    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }

    @Bean
    public CommandLineRunner runApp() {
        return args -> {

            RepositoryType selectedType = RepositoryType.JSON;
            if (args.length > 0 && args[0].equalsIgnoreCase("csv")) {
                selectedType = RepositoryType.CSV;
            }

            // Create task repository based on selected type (JSON or CSV)
            TaskRepository repository = RepositoryStrategyFactory.createRepository(selectedType);

            // Initialize task service
            TaskService taskService = new TaskServiceImpl(repository);

            // Add default tasks if the task list is empty
            if (taskService.getAllTasks().isEmpty()) {
                taskService.addTask(new Task("Learn Java", "Start with the basics", TaskStatus.NEW));
                taskService.addTask(new Task("Write a project", "OOP + files", TaskStatus.IN_PROGRESS));
            }

            // Auto-save service initialization
            AutoSaveService autoSaveService = new AutoSaveService(repository, taskService);
            autoSaveService.startAutoSave(30);

            // Start the console UI (blocking call)
            ConsoleUI consoleUI = new ConsoleUI(taskService);
            consoleUI.start();

            // Stop auto-save service
            autoSaveService.stopAutoSave();
        };
    }
}
