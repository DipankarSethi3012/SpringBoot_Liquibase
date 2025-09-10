package com.Liquibase.Liquibase.Demo.controller;

import com.Liquibase.Liquibase.Demo.dto.EmployeeDto;
import com.Liquibase.Liquibase.Demo.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/{email}")
    public ResponseEntity<?> getEmployeeFromEmail(@PathVariable String email) {
        return employeeService.getEmployee(email);
    }

    @GetMapping("/id/{employeeId}")
    public ResponseEntity<?> getEmployeeUsingID(@PathVariable Long employeeId) {
        return employeeService.getEmployee(employeeId);
    }

    @PostMapping
    public ResponseEntity<?> saveEmployee(@RequestBody EmployeeDto employeeDto) {
        return employeeService.saveEmployee(employeeDto);
    }

    @PutMapping
    public ResponseEntity<?> updateEmployee(@RequestBody EmployeeDto employeeDto) {
        return employeeService.updateEmployee(employeeDto);
    }
}
