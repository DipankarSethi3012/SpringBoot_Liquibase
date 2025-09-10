package com.Liquibase.Liquibase.Demo.service;

import com.Liquibase.Liquibase.Demo.dto.EmployeeDto;
import com.Liquibase.Liquibase.Demo.entity.Employee;
import com.Liquibase.Liquibase.Demo.repo.EmployeeRepo;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmployeeService {

    private static final Logger  logger = LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepo employeeRepo;

    public EmployeeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    //get employee using email
    public ResponseEntity<?> getEmployee(String email) {
        logger.info("Receive Request to fetch employee for email {}", email);
        Optional<Employee> employee = employeeRepo.findByEmail(email);
        if(employee.isEmpty()) {
            logger.info("Employee not present with the given email {}", email);
            return ResponseEntity.status(404).body("Employee not found with the given email" + email);
        }

        logger.info("Response: {}", employee.get());

        return ResponseEntity.ok(employee.get());
    }

        //get employee using employee Id
    public ResponseEntity<?> getEmployee(Long employeeId) {
        Optional<Employee> employee = employeeRepo.findById(employeeId);
        logger.info("Receive Request to fetch the employee using Id: {}", employeeId);
        if(employee.isEmpty()) {
            logger.info("Employee not present with the given Id: {}", employeeId);
            return ResponseEntity.status(404).body("Employee not present with the given Id");
        }
        logger.info("Response: {}", employee.get());
        return ResponseEntity.ok(employee.get());
    }

    //save employee to database
    public ResponseEntity<?> saveEmployee(EmployeeDto employeeDto) {
        logger.info("Receive request to save the employee: {}", employeeDto);
        Optional<Employee> dbEmployee = employeeRepo.findByEmail(employeeDto.getEmail());
        if(!dbEmployee.isEmpty()) {
            logger.info("Employee with given email is already present in db: {}", employeeDto.getEmail());
        }

        Employee employee = new Employee();
        employee.setName(employeeDto.getName());
        employee.setDepartment(employeeDto.getDepartment());
        employee.setEmail(employeeDto.getEmail());
        employee.setSalary(employeeDto.getSalary());

        employeeRepo.save(employee);

        logger.info("Employee saved to database: {}", employee);

        return ResponseEntity.ok(employeeDto);

    }

    //update Employee
    public ResponseEntity<?> updateEmployee(EmployeeDto employeeDto) {
        logger.info("Receive Request to update the employee: {}", employeeDto);
        Optional<Employee> dbEmployee = employeeRepo.findByEmail(employeeDto.getEmail());

        if(dbEmployee.isEmpty()) {
            logger.info("Employee with given email  is not present: {}", employeeDto.getEmail());
            return ResponseEntity.status(404).body("Employee with given email is not present in the email: " + employeeDto.getEmail());
        }

        Employee oldEmployee = dbEmployee.get();
        oldEmployee.setSalary(employeeDto.getSalary());
        oldEmployee.setDepartment(employeeDto.getDepartment());

        logger.info("Employee update successfully: {}", oldEmployee);

        employeeRepo.save(oldEmployee);
        logger.info("Response: {}", oldEmployee);

        return ResponseEntity.ok(oldEmployee);
    }

}
