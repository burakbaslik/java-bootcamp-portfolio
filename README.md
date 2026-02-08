# OBSS Code Camp & Java Learning Portfolio

This repository is a comprehensive collection of projects and exercises completed during the OBSS Code Camp and personal Java studies. It reflects my progression from core Java concepts to Enterprise frameworks.

## 📂 Project Structure and Contents

Below are detailed descriptions of the projects and modules included in this repository:

### 1. [week-one](./week-one) (Week 1)
Contains fundamental Java exercises performed during the first week of Code Camp.
- **Focus:** Java syntax, loops, conditional statements, and basic algorithms.
- **Content:** Simple console applications and introduction to data structures.

### 2. [week-two](./week-two) (Week 2)
Second-week studies covering Advanced Object-Oriented Programming (OOP) and Web fundamentals.
- **Modules:** Servlet bases, JSP fundamentals, and basic JDBC (Database connection) examples.
- **Examples:** Simple login pages, session management (Session/Cookie), and redirection operations.

### 3. [exception-handling](./exception-handling)
A module diving deep into error management in Java.
- **Features:** 
  - Usage of `try-catch-finally` blocks.
  - Creation of Custom Exception classes [`BuraakException`].
  - Strategies for throwing and catching exceptions.

### 4. [reflection-annotations](./reflection-annotations)
Advanced examples examining Java's dynamic features and metadata management.
- **Reflection API:** Inspecting/modifying classes, methods, and fields at runtime.
- **Custom Annotations:** Creating and processing custom annotations.

### 5. [spring-practice](./spring-practice)
Comprehensive practices regarding the Spring ecosystem. This folder contains multiple sub-projects:

#### 🔹 [spring-practice/spring-data-jpa](./spring-practice/spring-data-jpa)
- **Topic:** Data persistence and ORM (Object-Relational Mapping).
- **Technologies:** Spring Data JPA, Hibernate, MySQL.
- **Function:** Mapping database tables to Java classes and performing CRUD (Create, Read, Update, Delete) operations.

#### 🔹 [spring-practice/exception-management](./spring-practice/exception-management/exception-management)
- **Topic:** Centralized error management in Spring Boot applications.
- **Technologies:** `@ControllerAdvice`, `@ExceptionHandler`.

#### 🔹 [spring-practice/springsecurity](./spring-practice/springsecurity)
Projects implementing different authentication methods with Spring Security:
- **[basic-auth](./spring-practice/springsecurity/basic-auth):** Basic HTTP Authentication implementation.
- **[in-memory](./spring-practice/springsecurity/in-memory):** Simple authentication system where users are stored in memory (RAM).
- **[jwt-token](./spring-practice/springsecurity/jwt-token):** Modern and secure, JSON Web Token (JWT) based authentication API.
- **[userLoginAndRegister](./spring-practice/springsecurity/userLoginAndRegister):** Full-featured user registration and login flows.

---

## 🛠️ Technologies
Core technologies used in these projects:
- **Languages:** Java 8+, SQL
- **Frameworks & Libraries:** Spring Boot, Spring Security, Spring Data JPA, Hibernate
- **Tools:** Maven, IntelliJ IDEA, MySQL

## 🚀 Setup and Execution

Before running these projects in your local environment, you must configure **Environment Variables**. For security reasons, database passwords and secret keys have been removed from the code.

Please review the **[ENVIRONMENT_SETUP.md](./ENVIRONMENT_SETUP.md)** file for installation instructions.

Generally, to build Maven projects, you can use:
```bash
mvn clean install
```
