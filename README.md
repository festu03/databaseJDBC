# DatabaseJDBC

This project is a simple Java application that demonstrates how to connect to a database using JDBC (Java Database Connectivity).  
The main purpose is to show basic database operations such as connecting, querying, and updating data from a Java program.

## Features
- Establishes a connection to a database using JDBC
- Executes SQL queries and updates
- Demonstrates basic database interaction in Java

## Database
This project uses the H2 in-memory database for testing purposes.  
You can easily modify the configuration to use any database supported by a JDBC driver (e.g., MySQL, PostgreSQL, etc.) by updating the connection details in the code and adding the appropriate driver dependency in `pom.xml`.

## Prerequisites
- Java Development Kit (JDK) 8 or higher
- Maven (for building the project)
- A supported database (e.g., H2, MySQL, PostgreSQL, etc.)
- JDBC driver for your database (add dependency in `pom.xml` if needed)

## Notes
- Make sure your database server is running and accessible (if not using H2 in-memory).
- Update the JDBC URL, username, and password in the code as needed.
