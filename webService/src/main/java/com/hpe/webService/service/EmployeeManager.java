package com.hpe.webService.service;


import com.hpe.webService.model.Employee;
import com.hpe.webService.model.Employees;
import org.springframework.stereotype.Service;

@Service
public class EmployeeManager {

    private final Employees employees = new Employees();

    public EmployeeManager() {
        // Hardcoded initial employees
        employees.getEmployees().add(new Employee("1", "Praveen", "Kumar", "neevarp02082003@gmail.com", "Software Engineer"));
        employees.getEmployees().add(new Employee("2", "Jane", "Smith", "jane0009@gmail.com", "Developer"));
    }

    public Employees getAllEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.getEmployees().add(employee);
    }
}
