# Student Result Management System

A modern, premium Student Result Management System built with Java (Spring Boot), JDBC, and MySQL.

## Features
- **Interactive Dashboard**: Real-time stats and top performers.
- **Student Management**: Full CRUD operations for student records.
- **Marks Entry**: Easy subject-wise marks entry for students.
- **Ranking System**: Automated class ranking based on total marks.
- **Report Generation**: One-click academic performance report (printable).
- **Export Data**: Export rankings to CSV.

## Tech Stack
- **Backend**: Java 17+, Spring Boot, JDBC.
- **Database**: MySQL.
- **Frontend**: HTML5, CSS3 (Gradients & Glassmorphism), Vanilla JavaScript, Lucide Icons.

## Setup Instructions

### 1. Database Setup
1. Open your MySQL client (e.g., MySQL Workbench or CLI).
2. Create a database named `student_result_db`:
   ```sql
   CREATE DATABASE student_result_db;
   ```
3. The application is configured to automatically create tables and insert default subjects on startup using `src/main/resources/schema.sql`.

### 2. Configuration
Update `src/main/resources/application.properties` with your MySQL credentials:
```properties
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### 3. Running the Application
If you have Maven installed, run:
```bash
mvn spring-boot:run
```
Alternatively, open the project in your favorite IDE (IntelliJ, Eclipse, VS Code) and run `StudentResultManagementApplication.java`.

### 4. Access the UI
Once the server starts, open your browser and navigate to:
[http://localhost:8080](http://localhost:8080)

## Project Structure
- `src/main/java`: Backend source code (Models, DAOs, Services, Controllers).
- `src/main/resources/static`: Frontend assets (HTML, CSS, JS).
- `src/main/resources/schema.sql`: Database initialization script.
