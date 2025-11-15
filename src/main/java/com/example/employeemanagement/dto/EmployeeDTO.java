package com.example.employeemanagement.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class EmployeeDTO {
    private Long id;
    private String name;
    private String email;
    private String departmentName;
    private String departmentId;
}

