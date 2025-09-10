-- liquibase formatted sql

-------------------------------------------------
-- ChangeSet 1: Create employee table
-------------------------------------------------
-- changeset dipankar:1
-- Preconditions:
-- 1. Only run if DB is MySQL
-- 2. Only run if employee table does NOT already exist
-- 3. Ensure no column mismatch (avoid duplicate)
-- 4. Ensure a sequence is not already present
-- 5. Ensure index/primary key/foreign key not duplicated
-- 6. Extra SQL check (e.g., no employees with invalid salary)
-- preconditions onFail:MARK_RAN onError:HALT
-- precondition-dbms type:mysql
-- precondition-not
-- precondition-table-exists tableName:employee
-- precondition-not
-- precondition-column-exists tableName:employee columnName:employee_id
-- precondition-not
-- precondition-sequence-exists sequenceName:employee_seq
-- precondition-not
-- precondition-index-exists tableName:employee indexName:emp_idx
-- precondition-not
-- precondition-primarykey-exists primaryKeyName:pk_employee
-- precondition-sql-check expectedResult:0 SELECT COUNT(*) FROM information_schema.tables WHERE table_name='employee'
CREATE TABLE employee (
    employee_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    department VARCHAR(255) NOT NULL,
    salary BIGINT NOT NULL
);
-- rollback DROP TABLE employee;


-------------------------------------------------
-- ChangeSet 2: Create admins table
-------------------------------------------------
-- changeset dipankar:2
-- Preconditions:
-- Run only if table does not exist and DB is PostgreSQL
-- preconditions onFail:MARK_RAN
-- precondition-dbms type:postgresql
-- precondition-not
-- precondition-table-exists tableName:admins
CREATE TABLE admins (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50),
    password VARCHAR(255)
);
-- rollback DROP TABLE admins;


-------------------------------------------------
-- ChangeSet 3: Create projects table
-------------------------------------------------
-- changeset dipankar:3
-- Preconditions:
-- 1. Run only if table does not exist
-- 2. Validate no foreign key conflict
-- 3. SQL check: no duplicate project names already in DB
-- preconditions onFail:MARK_RAN
-- precondition-not
-- precondition-table-exists tableName:projects
-- precondition-not
-- precondition-foreignkey-exists foreignKeyName:fk_project_employee
-- precondition-sql-check expectedResult:0 SELECT COUNT(*) FROM projects WHERE project_name IS NULL
CREATE TABLE projects (
    id INT AUTO_INCREMENT PRIMARY KEY,
    project_name VARCHAR(100) NOT NULL,
    description TEXT,
    start_date DATE,
    end_date DATE
);
-- rollback DROP TABLE projects;

-- changeset dipankar:4
-- Preconditions:
-- 1. Run only if DB is MySQL
-- 2. Run only if departments table does not already exist
-- 3. Ensure no duplicate column
-- 4. Check with custom SQL (must return 0 rows for success)
-- preconditions onFail:MARK_RAN onError:HALT
-- precondition-dbms type:mysql
-- precondition-not
-- precondition-table-exists tableName:departments
-- precondition-not
-- precondition-column-exists tableName:departments columnName:dept_id
-- precondition-sql-check expectedResult:0 SELECT COUNT(*) FROM information_schema.tables WHERE table_name='departments'

CREATE TABLE departments (
    dept_id INT AUTO_INCREMENT PRIMARY KEY,
    dept_name VARCHAR(100) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- rollback DROP TABLE departments;
