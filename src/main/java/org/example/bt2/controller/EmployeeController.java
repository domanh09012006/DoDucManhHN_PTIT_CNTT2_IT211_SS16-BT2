package org.example.bt2.controller;

import org.example.bt2.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @GetMapping
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1L, "Nguyễn Văn A", 15000000.0));
        employees.add(new Employee(2L, "Trần Thị B", 18000000.0));
        employees.add(new Employee(3L, "Lê Văn C", 20000000.0));
        return employees;
    }
}