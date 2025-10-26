CREATE DATABASE companydb;
USE companydb;

CREATE TABLE Employee (
    EmpID INT PRIMARY KEY AUTO_INCREMENT,
    Name VARCHAR(100),
    Salary DOUBLE
);

INSERT INTO Employee (Name, Salary) VALUES
('Alice', 50000),
('Bob', 45000),
('Charlie', 60000);
