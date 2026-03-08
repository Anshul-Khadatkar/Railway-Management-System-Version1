-- Add passenger_count column to bookings table
-- Run this script if the column doesn't exist and you're getting the error

USE bookingdb;

-- Add the passenger_count column if it doesn't exist
ALTER TABLE bookings 
ADD COLUMN IF NOT EXISTS passenger_count INT NOT NULL DEFAULT 1;

-- Update existing records to set passenger_count based on actual passenger data
-- This assumes you have a passengers table with booking_id foreign key
UPDATE bookings b 
SET passenger_count = (
    SELECT COUNT(*) 
    FROM passengers p 
    WHERE p.booking_id = b.id
) 
WHERE EXISTS (
    SELECT 1 
    FROM passengers p 
    WHERE p.booking_id = b.id
);

-- For bookings without passengers (if any), set default to 1
UPDATE bookings 
SET passenger_count = 1 
WHERE passenger_count = 0 OR passenger_count IS NULL;