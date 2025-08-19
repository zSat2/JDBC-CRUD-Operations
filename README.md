# JDBC CRUD Operations

A Java application demonstrating CRUD (Create, Read, Update, Delete) operations using JDBC with MySQL database.

## Project Structure

- `config/DatabaseConfig.java` - Database connection configuration
- `model/User.java` - User entity class
- `dao/UserDAO.java` - Data Access Object for User operations
- `Main.java` - Main application demonstrating all operations

## Prerequisites

- Java JDK
- MySQL Server
- MySQL Connector/J (JDBC driver)

## Setup

1. Make sure MySQL server is running
2. Configure database credentials in `config/DatabaseConfig.java` if needed:
   - Default username: root
   - Default password: Sattu
   - Default port: 3306

## How to Run

1. Compile all Java files:
```bash
javac config\DatabaseConfig.java model\User.java dao\UserDAO.java Main.java
```

2. Run the program with MySQL connector in classpath:
```bash
java -cp ".;path\to\mysql-connector.jar" Main
```

## Features

- Database and table creation
- Insert user records
- Retrieve all users
- Get user by ID
- Update user information
- Delete user records
