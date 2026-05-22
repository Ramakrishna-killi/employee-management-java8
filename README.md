# Employee Management System (Java 8 + Spring Boot + MySQL)

A simple REST-based Employee Management System built using:
- Java 8
- Spring Boot
- JDBC (Spring JdbcTemplate)
- MySQL
- Maven
- REST APIs
- Java 8 Features (Streams, Lambda, Optional, CompletableFuture)

---

## 🚀 Features

- Add Employee
- Get All Employees
- Get Employee by ID
- Filter Employees (Salary > 50000)
- Sort Employees by Salary
- Update Employee Salary
- Delete Employee
- Async processing using CompletableFuture
- Functional programming using Streams & Lambdas

---

## 🛠️ Tech Stack

- Java 8
- Spring Boot 2.7.x
- Maven
- MySQL
- JDBC Template

---

## 🗄️ Database Setup

Create database and table:

```sql
CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    department VARCHAR(100),
    salary DOUBLE
);