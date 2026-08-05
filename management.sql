-- ===========================================
-- Student Management System Database
-- ===========================================

-- Create Database
CREATE DATABASE IF NOT EXISTS studentmanagement;

-- Use Database
USE studentmanagement;

-- ===========================================
-- Create Students Table
-- ===========================================

CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    course VARCHAR(100) NOT NULL,
    semester INT NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(15) NOT NULL
);

-- ===========================================
-- Insert Sample Data
-- ===========================================

INSERT INTO students (name, course, semester, email, phone) VALUES
('Rahul Sharma', 'BCA', 3, 'rahul@gmail.com', '9876543210'),
('Priya Singh', 'BCA', 3, 'priya@gmail.com', '9876543211'),
('Aman Verma', 'BCA', 3, 'aman@gmail.com', '9876543212'),
('Neha Gupta', 'BCA', 3, 'neha@gmail.com', '9876543213'),
('Rohit Kumar', 'BCA', 3, 'rohit@gmail.com', '9876543214');

-- ===========================================
-- View All Students
-- ===========================================

SELECT * FROM students;