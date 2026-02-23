-- Database Setup Script for AI Resume Screening System
-- Run this script in MySQL Workbench or MySQL Command Line

-- Create Database
CREATE DATABASE IF NOT EXISTS resume_screening_db;

-- Use Database
USE resume_screening_db;

-- Show confirmation
SELECT 'Database resume_screening_db created successfully!' AS Status;

-- Show all tables (will be empty initially - Spring Boot will create them)
SHOW TABLES;
