package com.hpe.webService.controller;


import com.hpe.webService.model.Employee;
import com.hpe.webService.model.Employees;
import com.hpe.webService.service.EmployeeManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeManager employeeManager;

    @Test
    void testGetEmployees() throws Exception {
        Employees employees = new Employees();
        employees.setEmployees(Arrays.asList(
                new Employee("1", "John", "Doe", "john@example.com", "Manager")
        ));

        when(employeeManager.getAllEmployees()).thenReturn(employees);

        mockMvc.perform(get("/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employees[0].first_name").value("John"))
                .andExpect(jsonPath("$.employees[0].title").value("Manager"));
    }

    @Test
    void testAddEmployee() throws Exception {
        String employeeJson = """
            {
              "employee_id": "2",
              "first_name": "Jane",
              "last_name": "Smith",
              "email": "jane@example.com",
              "title": "Developer"
            }
        """;

        mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(employeeJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.first_name").value("Jane"))
                .andExpect(jsonPath("$.title").value("Developer"));
    }
}
