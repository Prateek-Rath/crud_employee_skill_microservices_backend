-- 1. Create the 'employee' table
CREATE TABLE employee (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    email VARCHAR(255) NOT NULL UNIQUE
);

-- 2. Create the 'skill' table
CREATE TABLE skill (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL UNIQUE,
    category VARCHAR(255)
);

-- 3. Create the 'employee_skill' table (Junction/Linking Table)
-- Note: Hyphens are generally avoided in SQL table names, 
-- so the JPA annotation 'employee-skill' is converted to 'employee_skill'.
CREATE TABLE employee_skill (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    employee_id BIGINT,
    skill_id BIGINT,
    
    -- Optional: Define Foreign Keys for data integrity
    FOREIGN KEY (employee_id) REFERENCES employee(id),
    FOREIGN KEY (skill_id) REFERENCES skill(id)
);

-- Optional: Create a composite index/unique constraint 
-- to prevent an employee from being linked to the same skill twice.
CREATE UNIQUE INDEX uk_employee_skill ON employee_skill (employee_id, skill_id);
