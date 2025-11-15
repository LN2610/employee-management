package com.example.employeemanagement.service.impl;

import com.example.employeemanagement.model.Department;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.service.EmployeeService;
import com.example.employeemanagement.service.UtilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpoyeeServiceImpl implements EmployeeService {
    //Module 4: Implementing Service Layer
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final UtilityService utilityService;


    @Override
    public Employee save(Employee e) {
        e.setName(utilityService.formatEmployeeName(e.getName()));
        return employeeRepository.save(e);
    }

    @Override
    public Employee get(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    @Override
    public void delete(Long id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public List<Employee> searchByName(String name) {
        return employeeRepository.findByNameContainingIgnoreCase(name);
    }
    @Override
    public List<Employee> searchByDepartment(Department department){
        return employeeRepository.findByDepartment(department);
    }
}
