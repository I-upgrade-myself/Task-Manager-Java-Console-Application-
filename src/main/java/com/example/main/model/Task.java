package com.example.main.model;

import com.opencsv.bean.CsvBindByName;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    private Long id;
@CsvBindByName
private String title;

@CsvBindByName
private String description;

@CsvBindByName
private TaskStatus status;

public Task(String title, String description, TaskStatus status) {
    this.title = title;
    this.description = description;
    this.status = status;
}


}
