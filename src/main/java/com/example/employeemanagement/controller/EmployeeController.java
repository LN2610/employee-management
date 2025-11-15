package com.example.employeemanagement.controller;

import com.example.employeemanagement.dto.EmployeeDTO;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequiredArgsConstructor
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final ModelMapper modelMapper;

    @GetMapping("/list")
    public String listEmployees(Model model) {
        List<EmployeeDTO> employees = employeeService.getAll()
                .stream()
                .map(emp -> modelMapper.map(emp, EmployeeDTO.class))
                .toList();
        model.addAttribute("employees", employees);
        return "employees/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new EmployeeDTO());
        return "employees/add";
    }

    @PostMapping("/add")
    public String addEmployee(@Valid @ModelAttribute("employee") EmployeeDTO dto,
                              BindingResult result, Model model) {
        if(result.hasErrors()) return "employees/add";

        Employee emp = modelMapper.map(dto, Employee.class);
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
}

