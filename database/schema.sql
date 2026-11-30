
CREATE DATABASE IF NOT EXISTS urbansense
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE urbansense;

CREATE TABLE IF NOT EXISTS complaints (
  id INT PRIMARY KEY AUTO_INCREMENT,
  citizen_name VARCHAR(100) NOT NULL,
  category VARCHAR(60) NOT NULL,
  description VARCHAR(1000) NOT NULL,
  location VARCHAR(180) NOT NULL,
  priority ENUM('Low', 'Medium', 'High') DEFAULT 'Medium',
  status ENUM('Pending', 'In Progress', 'Resolved') DEFAULT 'Pending',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Optional sample record
INSERT INTO complaints
  (citizen_name, category, description, location, priority, status)
SELECT
  'Sample Citizen',
  'Waste Management',
  'Garbage has not been collected for three days.',
  'Example Sector',
  'Medium',
  'Pending'
WHERE NOT EXISTS (
  SELECT 1 FROM complaints
  WHERE citizen_name = 'Sample Citizen'
    AND location = 'Example Sector'
);
