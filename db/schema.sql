-- Lost & Found Management System Database Schema
CREATE DATABASE IF NOT EXISTS lost_and_found_db;
USE lost_and_found_db;

-- Users Table
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    contact VARCHAR(20) NOT NULL
);

-- Items Table
CREATE TABLE IF NOT EXISTS items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    description TEXT,
    status VARCHAR(10) NOT NULL CHECK (status IN ('LOST', 'FOUND')),
    date_reported DATE NOT NULL,
    location VARCHAR(150) NOT NULL,
    reported_by VARCHAR(100) NOT NULL,
    contact_info VARCHAR(100) NOT NULL
);

-- Insert a default test user
INSERT INTO users (username, password, full_name, contact) 
VALUES ('admin', 'admin123', 'System Administrator', '1234567890')
ON DUPLICATE KEY UPDATE username=username;

-- Insert some sample lost and found items
INSERT INTO items (name, category, description, status, date_reported, location, reported_by, contact_info) VALUES
('iPhone 13', 'Electronics', 'Black color, black silicone case, lock screen wallpaper is a cat.', 'LOST', '2026-06-10', 'Library Ground Floor', 'John Doe', 'john.doe@email.com'),
('Leather Wallet', 'Personal Items', 'Brown leather wallet containing a student ID card and cash.', 'LOST', '2026-06-11', 'Main Cafeteria', 'Jane Smith', 'jane.smith@email.com'),
('Water Bottle', 'Accessories', 'Blue metal Hydro Flask water bottle.', 'FOUND', '2026-06-12', 'Block A Seminar Hall', 'Professor Davis', 'davis@email.com'),
('Java Programming Book', 'Books', 'Introduction to Java Programming 11th Edition, named tag inside.', 'FOUND', '2026-06-13', 'Lab 3, CSE Dept', 'Lab Assistant', 'lab.assistant@email.com');
