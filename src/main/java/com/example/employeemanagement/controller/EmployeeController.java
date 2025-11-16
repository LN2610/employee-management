package com.example.employeemanagement.controller;

import com.example.employeemanagement.dto.EmployeeDTO;
import com.example.employeemanagement.model.Department;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@Controller
@RequiredArgsConstructor
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final ModelMapper modelMapper;
    private final DepartmentRepository departmentRepository;

    @GetMapping("/list")
    public String listEmployees(Model model) {
        List<EmployeeDTO> employees = employeeService.getAll()
                .stream()
                .map(emp -> modelMapper.map(emp, EmployeeDTO.class))
                .toList();
        model.addAttribute("employees", employees);
        return "employees/list";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new EmployeeDTO());
        model.addAttribute("departments", departmentRepository.findAll());
        return "employees/add";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add")
    public String addEmployee(@ModelAttribute EmployeeDTO dto) {
        Employee emp = modelMapper.map(dto, Employee.class);

        if (dto.getDepartmentId() != null) {
            Department dept = departmentRepository.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            emp.setDepartment(dept);
        }

        employeeService.save(emp);
        return "redirect:/employees/list";
    }

    @GetMapping("/search")
    public String searchEmployees(@RequestParam("q") String query, Model model) {
        List<EmployeeDTO> results = employeeService.searchByName(query)
                .stream()
                .map(emp -> modelMapper.map(emp, EmployeeDTO.class))
                .toList();
        model.addAttribute("employees", results);
        return "employees/list";
    }

    @GetMapping("/count")
    public Map<String, Long> getTotalEmployees() {
        long count = employeeService.getTotalEmployees();
        return Map.of("totalEmployees", count);
    }
    @GetMapping("/statistics")
    public String showStatistics(Model model) {
        long totalEmployees = employeeService.countTotalEmployees();
        List<Object[]> departmentStats = employeeService.getEmployeeCountByDepartment();
    
        model.addAttribute("totalEmployees", totalEmployees);
        model.addAttribute("departmentStats", departmentStats);
        return "employees/statistics";
}
}

