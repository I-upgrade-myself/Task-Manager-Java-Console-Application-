package com.example.main.repository;

import com.example.main.model.RepositoryType;

public class RepositoryStrategyFactory {
    
    public static TaskRepository createRepository(RepositoryType type) {
        switch (type) {
            case CSV:
                return new CsvTaskRepository();
            case JSON:
                return new JsonTaskRepository();
        
            default:
                return new JsonTaskRepository();
        }
    }
}
