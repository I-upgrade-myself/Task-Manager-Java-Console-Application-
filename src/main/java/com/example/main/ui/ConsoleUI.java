package com.example.main.ui;

import com.example.main.exception.TaskNotFoundException;
import com.example.main.model.Task;
import com.example.main.model.TaskStatus;
import com.example.main.service.TaskService;

import java.util.List;
import java.util.Scanner;

public class ConsoleUI {

    private final TaskService taskService;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleUI(TaskService taskService) {
        this.taskService = taskService;
    }

    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addTask();
                case "2" -> editTask();
                case "3" -> deleteTask();
                case "4" -> showTasks();
                case "5" -> filterTasks();
                case "0" -> running = false;
                default -> System.out.println("Invalid command. Try again.");
            }
        }
        System.out.println("Exiting the program.");
    }

    private void printMenu() {
        System.out.println("\n=== Menu ===");
        System.out.println("1. Add Task");
        System.out.println("2. Edit Task");
        System.out.println("3. Delete Task");
        System.out.println("4. Show All Tasks");
        System.out.println("5. Filter Tasks by Status");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    private void addTask() {
        System.out.println("\n--- Add Task ---");
        System.out.print("Enter title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter description: ");
        String description = scanner.nextLine().trim();

        TaskStatus status = inputStatus();

        Task task = new Task(title, description, status);
        taskService.addTask(task);
        System.out.println("Task added.");
    }

    private void editTask() {
        try {
            System.out.print("\nEnter task ID to edit: ");
            int id = inputInt();

            Task existing = taskService.getTaskById(id);
            if (existing == null) {
                throw new TaskNotFoundException("Task with ID " + id + " not found.");
            }

            System.out.print("Enter new title (leave empty to keep unchanged): ");
            String title = scanner.nextLine().trim();

            System.out.print("Enter new description (leave empty to keep unchanged): ");
            String description = scanner.nextLine().trim();

            System.out.println("Enter new status (leave empty to keep unchanged): ");
            TaskStatus status = inputStatusAllowEmpty();

            if (!title.isEmpty()) existing.setTitle(title);
            if (!description.isEmpty()) existing.setDescription(description);
            if (status != null) existing.setStatus(status);

            taskService.editTask(id, existing);
            System.out.println("Task updated.");

        } catch (TaskNotFoundException e) {
            System.out.println("❗ " + e.getMessage());
        }
    }

    private void deleteTask() {
        try {
            System.out.print("\nEnter task ID to delete: ");
            int id = inputInt();
            boolean deleted = taskService.deleteTask(id);

            if (deleted) {
                System.out.println("Task deleted.");
            } else {
                throw new TaskNotFoundException("Task with ID " + id + " not found.");
            }

        } catch (TaskNotFoundException e) {
            System.out.println("❗ " + e.getMessage());
        }
    }

    private void showTasks() {
        System.out.println("\n--- All Tasks ---");
        List<Task> tasks = taskService.getAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        tasks.forEach(System.out::println);
    }

    private void filterTasks() {
        System.out.println("\n--- Filter Tasks ---");
        TaskStatus status = inputStatus();
        List<Task> filtered = taskService.findByStatus(status);
        if (filtered.isEmpty()) {
            System.out.println("No tasks found with status " + status + ".");
        } else {
            filtered.forEach(System.out::println);
        }
    }

    // Helper methods for input

    private TaskStatus inputStatus() {
        while (true) {
            System.out.print("Enter status (NEW, IN_PROGRESS, DONE): ");
            String input = scanner.nextLine().trim().toUpperCase();
            try {
                return TaskStatus.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid status, try again.");
            }
        }
    }

    private TaskStatus inputStatusAllowEmpty() {
        System.out.print("Status (NEW, IN_PROGRESS, DONE) or leave empty: ");
        String input = scanner.nextLine().trim().toUpperCase();
        if (input.isEmpty()) return null;
        try {
            return TaskStatus.valueOf(input);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status, keeping unchanged.");
            return null;
        }
    }

    private int inputInt() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}
