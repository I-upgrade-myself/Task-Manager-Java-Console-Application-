package com.example.main.repository;

import com.example.main.model.Task;
import com.opencsv.bean.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvTaskRepository implements TaskRepository {
    private final File file = new File("tasks.csv");

    @Override
    public void saveTasks(List<Task> tasks) {
        try (Writer writer = new FileWriter(file)) {
            StatefulBeanToCsv<Task> beanToCsv = new StatefulBeanToCsvBuilder<Task>(writer)
                    .withApplyQuotesToAll(false)
                    .build();
            beanToCsv.write(tasks);
        } catch (Exception e) {
            System.out.println("Error saving CSV: " + e.getMessage());
        }
    }

    @Override
    public List<Task> loadTasks() {
        if (!file.exists()) return new ArrayList<>();
        try (Reader reader = new FileReader(file)) {
            CsvToBean<Task> csvToBean = new CsvToBeanBuilder<Task>(reader)
                    .withType(Task.class)
                    .withIgnoreLeadingWhiteSpace(true)
                    .build();
            return csvToBean.parse();
        } catch (IOException e) {
            System.out.println("Error reading CSV: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
