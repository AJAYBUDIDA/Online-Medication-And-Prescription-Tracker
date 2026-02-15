-- Database Schema for Online Medication and Prescription Tracker
-- Milestone 1: Final Production Database Setup

-- 1. Create Database
CREATE DATABASE IF NOT EXISTS medication_db;
USE medication_db;

-- 2. Roles Table
CREATE TABLE IF NOT EXISTS roles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(20) DEFAULT NULL
);

-- 3. Users Table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(20) NOT NULL,
    email VARCHAR(50) NOT NULL,
    password VARCHAR(120) NOT NULL,
    UNIQUE (username),
    UNIQUE (email)
);

-- 4. User-Role Mapping Table
CREATE TABLE IF NOT EXISTS user_roles (
    user_id BIGINT NOT NULL,
    role_id INT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (role_id) REFERENCES roles(id)
);

-- 5. Profiles Table
CREATE TABLE IF NOT EXISTS profiles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT UNIQUE,
    address VARCHAR(255) DEFAULT NULL,
    license_number VARCHAR(255) DEFAULT NULL,
    medical_history VARCHAR(255) DEFAULT NULL,
    phone VARCHAR(255) DEFAULT NULL,
    shop_address VARCHAR(255) DEFAULT NULL,
    shop_name VARCHAR(255) DEFAULT NULL,
    specialization VARCHAR(255) DEFAULT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 6. Initial Data Seed (Roles)
INSERT IGNORE INTO roles(id, name) VALUES(1, 'ROLE_ADMIN');
INSERT IGNORE INTO roles(id, name) VALUES(2, 'ROLE_PATIENT');
INSERT IGNORE INTO roles(id, name) VALUES(3, 'ROLE_DOCTOR');
INSERT IGNORE INTO roles(id, name) VALUES(4, 'ROLE_PHARMACIST');
