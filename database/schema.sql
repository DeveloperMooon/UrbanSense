CREATE DATABASE IF NOT EXISTS urbansense
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE urbansense;

CREATE TABLE IF NOT EXISTS complaints (
  id INT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(120) NOT NULL,
  category VARCHAR(60) NOT NULL,
  description TEXT NOT NULL,
  location VARCHAR(180) NOT NULL,
  status ENUM('Pending', 'In Progress', 'Resolved') NOT NULL DEFAULT 'Pending',
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Optional sample record for a first-time demonstration:
INSERT INTO complaints (title, category, description, location, status)
SELECT 'Garbage collection delay', 'Waste Management',
       'Garbage has not been collected for three days.', 'Example Sector', 'Pending'
WHERE NOT EXISTS (
  SELECT 1 FROM complaints WHERE title = 'Garbage collection delay'
    AND location = 'Example Sector'
);
