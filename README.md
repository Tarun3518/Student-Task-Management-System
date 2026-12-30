# Student Task & Assignment Management System

A console-based task management application developed using **Java, JDBC, and MySQL**. The application allows users to create, view, update, delete, search, filter, and organize tasks with persistent database storage.

## Features

- **Add Tasks:** Create tasks with a title, description, priority, and completion status.
- **View Tasks:** Display all saved tasks.
- **Update Tasks:** Modify existing task details.
- **Delete Tasks:** Delete tasks with confirmation.
- **Search Tasks:** Find tasks using their unique ID.
- **Filter Tasks:** View completed tasks, pending tasks, or tasks based on priority.
- **Sort Tasks:** Organize tasks by priority (High, Medium, Low).
- **Input Validation:** Prevent empty fields and invalid priority or completion values.
- **Automatic ID Generation:** MySQL automatically generates unique task IDs.
- **Database Integration:** Store and retrieve task information using JDBC and MySQL.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- JDBC
- MySQL
- IntelliJ IDEA
- Git and GitHub

## Project Structure

```text
StudentTaskManager/
│
├── src/
│   ├── Main.java
│   ├── Task.java
│   ├── TaskManager.java
│   └── DBConnection.java
│
├── .gitignore
└── README.md
```

## Database Setup

1. Install MySQL and open MySQL Workbench.
2. Create the database:

```sql
CREATE DATABASE student_task_manager;
```

3. Create the tasks table:

```sql
USE student_task_manager;

CREATE TABLE tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    priority VARCHAR(20),
    completed BOOLEAN DEFAULT FALSE
);
```

## Configuration

The application uses environment variables for database credentials.

Configure the following variables before running the application:

| Variable | Value |
|---|---|
| DB_URL | jdbc:mysql://localhost:3306/student_task_manager |
| DB_USER | Your MySQL username |
| DB_PASSWORD | Your MySQL password |

Add MySQL Connector/J to the project dependencies.

**Note:** Do not upload database passwords or credentials to GitHub.

## How to Run

1. Clone this repository:

```bash
git clone https://github.com/Tarun3518/Student-Task-Management-System.git
```

2. Open the project in IntelliJ IDEA.
3. Configure the MySQL database and environment variables.
4. Add MySQL Connector/J to the project.
5. Run `Main.java`.
6. Use the console menu to manage your tasks.

## Learning Outcomes

This project helped demonstrate practical implementation of:

- Object-Oriented Programming concepts.
- JDBC database connectivity.
- SQL queries and database operations.
- Exception handling and input validation.
- Git version control and GitHub collaboration workflows.

## Author

**Tarun**

GitHub: [@Tarun3518](https://github.com/Tarun3518)