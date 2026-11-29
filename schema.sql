CREATE DATABASE IF NOT EXISTS student_management;
USE student_management;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    course VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Optional sample records for testing:
INSERT INTO students (name, email, course)
VALUES
    ('Aarav Sharma', 'aarav@example.com', 'Computer Science'),
    ('Diya Verma', 'diya@example.com', 'Information Technology')
ON DUPLICATE KEY UPDATE name = VALUES(name);
