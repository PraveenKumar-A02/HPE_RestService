package com.hpe.webService.controller;


import com.hpe.webService.model.Employee;
import com.hpe.webService.model.Employees;
import com.hpe.webService.service.EmployeeManager;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeManager employeeManager;

    public EmployeeController(EmployeeManager employeeManager) {
        this.employeeManager = employeeManager;
    }

    @GetMapping
    public Employees getEmployees() {
        return employeeManager.getAllEmployees();
    }

    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        employeeManager.addEmployee(employee);
        return employee;
    }
}

