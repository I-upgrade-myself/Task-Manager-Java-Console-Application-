# ✅ Task Manager (Java Console App)

A console-based task manager (TODO application) built with Java, featuring multithreading, repository strategies, logging, unit testing, and file persistence in JSON/CSV formats.

---

## 📦 Features

- ➕ Add tasks with title, description, and status (`NEW`, `IN_PROGRESS`, `DONE`)
- ✏️ Edit tasks (fully or partially)
- ❌ Delete tasks by ID
- 📋 View all tasks
- 🔍 Filter tasks by status
- 💾 Save tasks to file (JSON or CSV)
- 🧵 Automatic periodic saving (via `ScheduledExecutorService`)
- 🧪 Unit testing with JUnit 5 + Mockito
- 🪵 Logging using SLF4J + Logback

---

## 🚀 Getting Started

### ⚙️ Requirements

- Java 17+
- Maven 3.8+

## 🖥️ Console Menu

```text
=== Menu ===
1. Add Task
2. Edit Task
3. Delete Task
4. Show All Tasks
5. Filter Tasks by Status
0. Exit

src/
├── main/
│   ├── java/com/example/main/
│   │   ├── model/         # Task, TaskStatus, RepositoryType
│   │   ├── service/       # TaskService, TaskServiceImpl, AutoSaveService
│   │   ├── repository/    # TaskRepository, Json/Csv implementations, StrategyFactory
│   │   ├── ui/            # ConsoleUI (Console user interface)
│   │   ├── exception/     # Custom Exceptions
│   │   └── MainApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/example/main/
        ├── repository/
        └── service/



