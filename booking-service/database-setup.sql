-- Booking Service Database Setup Script
-- Railway Reservation System

-- Create database
CREATE DATABASE IF NOT EXISTS bookingdb;

-- Use the database
USE bookingdb;

-- Note: Tables will be auto-created by Spring Boot JPA with ddl-auto: update
-- This script is for reference and manual setup if needed

-- Bookings table structure (auto-created by JPA)
-- CREATE TABLE bookings (
--     id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     pnr VARCHAR(10) UNIQUE NOT NULL,
--     user_id BIGINT NOT NULL,
--     train_id BIGINT NOT NULL,
--     source_station VARCHAR(255) NOT NULL,
--     destination_station VARCHAR(255) NOT NULL,
--     journey_date DATE NOT NULL,
--     status VARCHAR(50) NOT NULL,
--     total_fare DOUBLE NOT NULL,
--     created_at DATETIME NOT NULL,
--     INDEX idx_pnr (pnr),
--     INDEX idx_user_id (user_id),
--     INDEX idx_train_id (train_id)
-- );

-- Passengers table structure (auto-created by JPA)
-- CREATE TABLE passengers (
--     passenger_id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     name VARCHAR(255) NOT NULL,
--     age INT NOT NULL,
--     gender VARCHAR(50) NOT NULL,
--     seat_number VARCHAR(50) NOT NULL,
--     booking_id BIGINT NOT NULL,
--     FOREIGN KEY (booking_id) REFERENCES bookings(id) ON DELETE CASCADE,
--     INDEX idx_booking_id (booking_id)
-- );

-- Sample queries for testing

-- View all bookings
-- SELECT * FROM bookings;

-- View all passengers
-- SELECT * FROM passengers;

-- View booking with passengers
-- SELECT b.*, p.* 
-- FROM bookings b 
-- LEFT JOIN passengers p ON b.id = p.booking_id 
-- WHERE b.pnr = 'YOUR_PNR_HERE';

-- View bookings by user
-- SELECT * FROM bookings WHERE user_id = 1;

-- View bookings by status
-- SELECT * FROM bookings WHERE status = 'CONFIRMED';

-- Count bookings by status
-- SELECT status, COUNT(*) as count 
-- FROM bookings 
-- GROUP BY status;

-- View recent bookings
-- SELECT * FROM bookings 
-- ORDER BY created_at DESC 
-- LIMIT 10;

-- Clean up (use with caution)
-- DELETE FROM passengers;
-- DELETE FROM bookings;
-- DROP TABLE passengers;
-- DROP TABLE bookings;
-- DROP DATABASE bookingdb;
