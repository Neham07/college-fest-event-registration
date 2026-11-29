CREATE DATABASE IF NOT EXISTS CollegeFestDB;
USE CollegeFestDB;

CREATE TABLE IF NOT EXISTS Students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    usn VARCHAR(30) NOT NULL UNIQUE,
    department VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(15) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS Events (
    event_id INT AUTO_INCREMENT PRIMARY KEY,
    event_name VARCHAR(150) NOT NULL UNIQUE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS Registrations (
    registration_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    event_id INT NOT NULL,
    registration_date DATE NOT NULL,
    CONSTRAINT fk_registrations_student
        FOREIGN KEY (student_id) REFERENCES Students(student_id),
    CONSTRAINT fk_registrations_event
        FOREIGN KEY (event_id) REFERENCES Events(event_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
