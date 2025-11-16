package com.example.employeemanagement.service;

import com.example.employeemanagement.model.Department;
import com.example.employeemanagement.model.Employee;

import java.util.List;

public interface EmployeeService {

    Employee save(Employee e);

    Employee get(Long id);

    List<Employee> getAll();

    void delete(Long id);

    List<Employee> searchByName(String name);
    List<Employee> searchByDepartment(Department department);

    long getTotalEmployees();

    long countTotalEmployees();
    List<Object[]> getEmployeeCountByDepartment();
}
