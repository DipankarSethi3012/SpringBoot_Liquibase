package com.Liquibase.Liquibase.Demo.dto;

public class EmployeeDto {

    private String email;
    private String department;
    private String name;
    private Long salary;


    public EmployeeDto(){}

    public EmployeeDto(String email, String department, String name, Long salary) {
        this.email = email;
        this.department = department;
        this.name = name;
        this.salary = salary;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getSalary() {
        return salary;
    }

    public void setSalary(Long salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "EmployeeDto{" +
                "email='" + email + '\'' +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
