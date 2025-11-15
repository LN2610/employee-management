package com.example.employeemanagement.controller;

import com.example.employeemanagement.dto.EmployeeDTO;
import com.example.employeemanagement.model.Department;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private List<Employee> employees = new ArrayList<>();

    //module 3
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employees;
    }
    @PostMapping
    public ResponseEntity<Employee> add(@RequestBody Employee e) {
        employees.add(e);
        return ResponseEntity.status(201).body(e);
    }
}

