# Environment Setup Guide

This project uses environment variables to manage sensitive configuration data (database credentials, API keys, etc.). Before running the applications, you must set the following environment variables on your system.

## Required Environment Variables

### Database Configuration (General)
These variables are used by various modules (`week-one`, `week-two`).

-   `DB_URL`: The JDBC URL for the database (e.g., `jdbc:mysql://localhost:3306/simpledb?serverTimezone=UTC`)
-   `DB_USER`: The database username (e.g., `root`)
-   `DB_PASSWORD`: The database password

### Spring Boot Applications
The Spring Boot applications in `spring-practice/` also require these variables.

#### `spring-data-jpa`
-   `SPRING_DATASOURCE_URL`: `jdbc:mysql://localhost:3306/studentchema`
-   `SPRING_DATASOURCE_USERNAME`: `root`
-   `SPRING_DATASOURCE_PASSWORD`: [Your Password]

#### `jwt-token`
-   `SPRING_DATASOURCE_URL`: `jdbc:mysql://localhost:3306/burak`
-   `SPRING_DATASOURCE_USERNAME`: `root`
-   `SPRING_DATASOURCE_PASSWORD`: [Your Password]
-   `JWT_KEY`: A secure, base64 encoded secret key for signing JWT tokens.

#### `userLoginAndRegister`
-   `SPRING_DATASOURCE_URL`: `jdbc:mysql://localhost:3306/loginandregister`
-   `SPRING_DATASOURCE_USERNAME`: `root`
-   `SPRING_DATASOURCE_PASSWORD`: [Your Password]

#### `exception-management`
-   `SPRING_DATASOURCE_URL`: `jdbc:mysql://localhost:3306/exception_managment`
-   `SPRING_DATASOURCE_USERNAME`: `root`
-   `SPRING_DATASOURCE_PASSWORD`: [Your Password]

## How to Set Environment Variables

### Windows (PowerShell)
```powershell
$env:DB_USER="root"
$env:DB_PASSWORD="your_password"
```
To make them permanent, search for "Edit the system environment variables" in the Start menu.

### Linux / macOS
```bash
export DB_USER="root"
export DB_PASSWORD="your_password"
```
Add these lines to your `.bashrc` or `.zshrc` file to make them permanent.

## Default Fallbacks
Some parts of the code may check for a `config/properties` file (which is git-ignored) if environment variables are not found, to facilitate local development. You can create this file locally based on the code's expectations.
