# Student Management System

A console-based Student Management System built with Core Java and MySQL.

## Features
- Add Student
- View All Students
- Update Student
- Delete Student

## Technologies Used
- Java (Core Java, OOPs, JDBC)
- MySQL Database
- Git & GitHub

## How to Run
1. Clone this repository
2. Setup MySQL database - create `student_db` and `students` table
3. Update password in `DatabaseConnection.java`
4. Compile: `javac -cp mysql-connector-j-9.7.0.jar *.java`
5. Run: `java -cp ".;mysql-connector-j-9.7.0.jar" Main`

## Database Schema
```sql
CREATE DATABASE student_db;
USE student_db;
CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    email VARCHAR(100),
    course VARCHAR(100)
);
```

## Author
Satyam Kumar