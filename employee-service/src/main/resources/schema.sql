CREATE TABLE IF NOT EXISTS employee (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  department VARCHAR(255) NOT NULL,
  position VARCHAR(255),
  salary DOUBLE
);

INSERT INTO employee(name, department, position, salary) VALUES
('Rahul', 'Engineering', 'Developer', 45000),
('Priya', 'HR', 'Recruiter', 35000),
('Amit', 'Engineering', 'DevOps', 50000);
