# Java Database & JDBC Management System

A console-based Student Management System built with Java 17, JDBC, and MySQL. It demonstrates relational database connectivity, SQL CRUD operations, prepared statements, and transaction handling.

## Features

- Add a student record
- View all student records
- Search for a student by ID
- Update a student's name, email, or course
- Delete a student record
- Uses `PreparedStatement` for parameterized SQL
- Uses JDBC transactions when inserting a record
- Separates database connection, model, DAO, and CLI layers

## Technologies

- Java 17
- MySQL 8+
- JDBC
- Maven

## Project structure

```text
Java-Database-JDBC-Management-System/
├── database/
│   └── schema.sql
├── src/main/java/com/example/studentmanager/
│   ├── Main.java
│   ├── DBConnection.java
│   ├── Student.java
│   └── StudentDAO.java
├── pom.xml
├── .gitignore
└── README.md
```

## 1. Create the database

1. Install and start MySQL Server.
2. Open MySQL Workbench or the MySQL command-line client.
3. Run the SQL in `database/schema.sql`.

This creates the `student_management` database and its `students` table.

## 2. Configure the database connection

Open `src/main/java/com/example/studentmanager/DBConnection.java`.

Update these values for your local MySQL setup:

- `DB_URL`
- `DB_USER`
- `DB_PASSWORD`

For a real deployment, do not commit database passwords to a public repository. Prefer environment variables or a secrets manager. The sample uses placeholders so no real credentials are included.

## 3. Run the application

From the project root, run:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.example.studentmanager.Main"
```

If your Maven installation does not have the exec plugin cached, you can run `Main.java` from IntelliJ IDEA or VS Code after importing the project as a Maven project.

## Menu options

1. Add student
2. View all students
3. Search student by ID
4. Update student
5. Delete student
0. Exit

## JDBC concepts demonstrated

- `DriverManager` and `Connection` establish the database connection.
- `PreparedStatement` executes parameterized SQL safely.
- `ResultSet` reads query results.
- DAO (Data Access Object) keeps SQL operations separate from the CLI.
- `setAutoCommit(false)`, `commit()`, and `rollback()` demonstrate transaction handling during insertion.

## Notes

- This is an educational starter project. Review and test it with your own MySQL configuration before submitting it.
- The project uses a Student Management System as the example domain; you can rename the entities if your internship mentor specified a different management domain.
