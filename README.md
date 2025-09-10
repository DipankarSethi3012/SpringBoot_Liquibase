# 📘 Database Migration Project with Liquibase & Spring Data JPA

## 🔹 What is Liquibase?
[Liquibase](https://www.liquibase.org/) is an **open-source database schema change management tool**.  
It helps developers and DBAs track, version, and deploy database changes consistently across environments (Dev, QA, Prod).

### ✅ Why use Liquibase?
- **Version control for DB** → tracks schema changes like Git does for code.  
- **Repeatable deployments** → same schema across all environments.  
- **Rollback support** → revert changes safely if needed.  
- **Preconditions** → validate state before applying changes.  
- **Automation** → works well with CI/CD pipelines.  
- **Supports multiple formats** → XML, YAML, JSON, SQL.  

---

## 🔹 About This Project
This project demonstrates **database migration and schema validation** using **Liquibase + Spring Boot + Spring Data JPA**.

### Features:
1. **Database Schema Creation with Liquibase**
   - Tables like `employee`, `admins`, and `projects` are created via Liquibase.
   - Changelogs are written in **SQL format** (`changelog.sql`).
   
2. **Data Migration**
   - Initial data is seeded using Liquibase changesets.
   
3. **Preconditions & Rollbacks**
   - Preconditions ensure safe execution (e.g., check if a table/column exists before creating).
   - Rollback conditions allow reverting changes when required.

4. **Schema Validation with JPA**
   - Configured **`spring.jpa.hibernate.ddl-auto=validate`** so JPA validates schema against entities.
   - Ensures code (`@Entity` annotations) and database stay in sync.
   - If mismatch occurs (e.g., missing column in Liquibase changelog), app will throw an error.

---

## 🔹 Workflow
1. **Liquibase** applies schema changes:
   - `changelog.sql` defines tables, constraints, seed data.  
   - Preconditions check DB state before applying.  
   - Rollback scripts provide safe reversal.

2. **Spring Data JPA** validates schema:
   - Entities are mapped with annotations.  
   - On startup, schema is validated against Liquibase-managed DB.  
   - Prevents accidental schema drift.

---

## 🔹 Best Practices Used
- **Liquibase = Schema**
  - Tables, columns, constraints, seed data, preconditions, rollbacks.  
- **JPA = Queries**
  - Business logic, joins, dynamic queries handled in repositories.  
- **Separation of concerns**  
  - Migration logic in Liquibase, application logic in code.  
- **Version-controlled migrations**  
  - Every change is in a unique, traceable changeset.  

---

## 🔹 Example Changelog (SQL)

```sql
-- liquibase formatted sql

-- changeset dipankar:1
CREATE TABLE employee (
    employee_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    department VARCHAR(255) NOT NULL,
    salary BIGINT NOT NULL
);
-- rollback DROP TABLE employee;

-- changeset dipankar:2
CREATE TABLE admins (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50),
    password VARCHAR(255)
);
-- rollback DROP TABLE admins;

-- changeset dipankar:3
-- preconditions onFail=HALT onError=HALT
-- precondition-sql-check expectedResult=0 SELECT COUNT(*) FROM information_schema.tables WHERE table_name='projects'
CREATE TABLE projects (
    id INT AUTO_INCREMENT PRIMARY KEY,
    project_name VARCHAR(100) NOT NULL,
    description TEXT,
    start_date DATE,
    end_date DATE
);
-- rollback DROP TABLE projects;
```

---

## 🔹 Tech Stack
- **Spring Boot**  
- **Spring Data JPA**  
- **Liquibase** (SQL changelogs)  
- **MySQL / PostgreSQL** (configurable)  

---

## 🔹 How to Run
1. Clone the repository.  
2. Configure your database in `application.properties`:  
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/mydb
   spring.datasource.username=root
   spring.datasource.password=yourpassword
   spring.jpa.hibernate.ddl-auto=validate
   spring.liquibase.change-log=classpath:db/changelog/db.changelog.sql
   ```
3. Run the Spring Boot application.  
4. Liquibase will apply migrations automatically.  
5. JPA will validate schema on startup.  

---

## 🔹 Conclusion
This project ensures:
- Database schema is **version-controlled**.  
- Schema changes are **safe and rollbackable**.  
- Application code and schema are **always in sync**.  
- **Separation of concerns**: Liquibase handles schema, JPA handles queries.  

---
