package com.hpe.webService.service;



import com.hpe.webService.model.Employee;
import com.hpe.webService.model.Employees;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeManagerTest {

    @Test
    void testGetAllEmployees() {
        EmployeeManager manager = new EmployeeManager();
        Employees employees = manager.getAllEmployees();

        assertNotNull(employees);
        assertTrue(employees.getEmployees().size() >= 2); // initial employees
    }

    @Test
    void testAddEmployee() {
        EmployeeManager manager = new EmployeeManager();
        Employee emp = new Employee("3", "Alice", "Brown", "alice@example.com", "Tester");

        manager.addEmployee(emp);

        assertEquals(3, manager.getAllEmployees().getEmployees().size());
        assertTrue(manager.getAllEmployees().getEmployees().contains(emp));
    }
}
