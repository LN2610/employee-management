package com.example.employeemanagement.service;

import com.example.employeemanagement.model.Employee;

import java.util.List;

public interface EmployeeService {

    Employee save(Employee e);

    Employee get(Long id);

    List<Employee> getAll();

    void delete(Long id);
}
