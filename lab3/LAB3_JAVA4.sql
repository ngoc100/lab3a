CREATE DATABASE LAB3_JAVA4;
GO

USE LAB3_JAVA4;
GO

CREATE TABLE departments(
    dept_id INT PRIMARY KEY IDENTITY(1,1),
    dept_name NVARCHAR(100)
);

CREATE TABLE employees(
    emp_code VARCHAR(20) PRIMARY KEY,
    full_name NVARCHAR(100),
    salary FLOAT,
    dept_id INT,
    FOREIGN KEY(dept_id)
        REFERENCES departments(dept_id)
);

CREATE TABLE users(
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(100),
    fullname NVARCHAR(100)
);

INSERT INTO departments(dept_name)
VALUES
(N'IT'),
(N'Marketing'),
(N'Kế Toán');

INSERT INTO employees
VALUES
('NV001',N'Nguyễn Văn A',1000,1),
('NV002',N'Trần Văn B',1500,1),
('NV003',N'Lê Văn C',1200,2);

INSERT INTO users
VALUES
('admin','123','Administrator');