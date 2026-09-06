# Student Management System

A full-stack Student Management System built with Java, Spring Boot, and REST APIs.

The backend provides RESTful APIs for managing student records, while the frontend provides a simple and user-friendly interface for interacting with the system.

## 🚀 Features

- Create student records
- View all students
- Update student information
- Delete student records
- Pagination
- Sorting
- Input validation
- DTO-based request and response handling
- Global exception handling
- Database integration
- REST API integration

## 🛠 Tech Stack

### Backend
- Java 17
- Spring Boot
- Spring Data JPA
- REST APIs
- MySQL
- Maven
- Jakarta Validation

### Frontend
- HTML5
- CSS3
- JavaScript

### Tools
- Git
- GitHub
- IntelliJ IDEA

## 🏗 Architecture

The backend follows a layered architecture:

Controller → Service → Repository → Database

Additional components:

DTO → Mapper → Exception Handling

## 📌 API Functionality

The REST API supports:

- Create Student
- Get Student
- Get All Students
- Update Student
- Delete Student
- Pagination and Sorting

## 🔐 Configuration

Database credentials are configured using environment variables.

Example:

```properties
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
