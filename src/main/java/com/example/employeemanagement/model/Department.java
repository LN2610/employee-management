package com.example.employeemanagement.model;

import jakarta.persistence.*;

@Entity
@Table (name = "department")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
}
