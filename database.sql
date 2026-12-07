CREATE DATABASE IF NOT EXISTS student_result_db;
USE student_result_db;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(120) NOT NULL,
    course VARCHAR(120) NOT NULL,
    marks DECIMAL(5,2) NOT NULL CHECK (marks >= 0 AND marks <= 100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Example query to view results:
SELECT id, name, course, marks,
       CASE
           WHEN marks >= 90 THEN 'A+'
           WHEN marks >= 80 THEN 'A'
           WHEN marks >= 70 THEN 'B'
           WHEN marks >= 60 THEN 'C'
           WHEN marks >= 50 THEN 'D'
           WHEN marks >= 40 THEN 'E'
           ELSE 'F'
       END AS grade
FROM students
ORDER BY id;
