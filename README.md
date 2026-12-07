# Student Result Management System

A Java console application using JDBC and MySQL to maintain student records and academic results.

## Features
- Add student records with course and marks
- View all student results
- Search a student by ID
- Update student details and marks
- Delete a student record
- Calculate grades from marks
- Use prepared statements for database operations

## Tech stack
- Java 17
- MySQL
- JDBC
- Maven

## Database setup
1. Install and start MySQL.
2. Run the SQL script in MySQL Workbench or the MySQL command line:

```sql
SOURCE database.sql;
```

## Configure database credentials
The application reads these environment variables:
- `DB_URL` (default: `jdbc:mysql://localhost:3306/student_result_db`)
- `DB_USER` (default: `root`)
- `DB_PASSWORD` (default: empty)

Set the variables to match your local MySQL configuration. Do not commit real passwords.

## Run with Maven
From the project root:

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.anas.studentresult.Main"
```

If you prefer to run from an IDE, import the project as a Maven project and run `Main.java`.

## Grade scale
| Marks | Grade |
|---|---|
| 90-100 | A+ |
| 80-89.99 | A |
| 70-79.99 | B |
| 60-69.99 | C |
| 50-59.99 | D |
| 40-49.99 | E |
| Below 40 | F |

## Project structure
```
.
├── database.sql
├── pom.xml
├── README.md
└── src/main/java/com/anas/studentresult/
    ├── DatabaseConnection.java
    ├── Main.java
    ├── Student.java
    └── StudentDAO.java
```
