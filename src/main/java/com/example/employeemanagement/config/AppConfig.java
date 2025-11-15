package com.example.employeemanagement.config;

import com.example.employeemanagement.dto.EmployeeDTO;
import com.example.employeemanagement.model.Employee;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();

        mapper.getConfiguration().setAmbiguityIgnored(true);
        mapper.typeMap(Employee.class, EmployeeDTO.class)
                .addMapping(src -> src.getDepartment().getId(), EmployeeDTO::setDepartmentId)
                .addMapping(src -> src.getDepartment().getName(), EmployeeDTO::setDepartmentName);

        return mapper;
    }
}
