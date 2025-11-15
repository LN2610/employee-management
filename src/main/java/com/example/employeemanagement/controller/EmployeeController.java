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
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;
    private final DepartmentRepository deptRepo;
    private final ModelMapper modelMapper;

    @GetMapping
    public List<EmployeeDTO> getAll() {
        return employeeService.getAll().stream()
                .map(emp -> {
                    EmployeeDTO dto = modelMapper.map(emp, EmployeeDTO.class);
                    if(emp.getDepartment() != null) {
                        dto.setDepartmentName(emp.getDepartment().getName());
                    }
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @PostMapping
    public EmployeeDTO add(@RequestBody EmployeeDTO dto) {
        Employee emp = modelMapper.map(dto, Employee.class);
        if(dto.getDepartmentName() != null) {
            Department dept = deptRepo.findByName(dto.getDepartmentName());
            emp.setDepartment(dept);
        }
        Employee saved = employeeService.save(emp);

        EmployeeDTO result = modelMapper.map(saved, EmployeeDTO.class);
        if(saved.getDepartment() != null) {
            result.setDepartmentName(saved.getDepartment().getName());
        }
        return result;
    }

    @GetMapping("/search")
    public List<EmployeeDTO> search(@RequestParam(required = false) String name,
                                    @RequestParam(required = false) String departmentName) {
        List<Employee> result;
        if(name != null) {
            result = employeeService.searchByName(name);
        } else if(departmentName != null) {
            Department dept = deptRepo.findByName(departmentName);
            result = employeeService.searchByDepartment(dept);
        } else {
            result = employeeService.getAll();
        }

        return result.stream()
                .map(emp -> {
                    EmployeeDTO dto = modelMapper.map(emp, EmployeeDTO.class);
                    if(emp.getDepartment() != null) {
                        dto.setDepartmentName(emp.getDepartment().getName());
                    }
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

