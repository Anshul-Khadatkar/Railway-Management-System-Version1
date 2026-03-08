-- Connect to your MySQL database and run this script

USE userdb;

-- Check if admin user exists
SELECT * FROM users WHERE email = 'admin@example.com';

-- If user doesn't exist, first register via API, then run:
UPDATE users SET role = 'ADMIN' WHERE email = 'admin@example.com';

-- Verify the update
SELECT id, name, email, role, created_at FROM users WHERE role = 'ADMIN';

-- If you want to create admin directly (replace 'your_encoded_password' with actual BCrypt hash):
-- INSERT INTO users (name, email, password, role, created_at) 
-- VALUES ('Admin User', 'admin@example.com', '$2a$10$your_encoded_password', 'ADMIN', NOW());