package com.example.employeemanagement.service;

import com.example.employeemanagement.dto.AuthRequest;
import com.example.employeemanagement.dto.AuthResponse;
import com.example.employeemanagement.security.Role;

public interface UserService {
    AuthResponse login(AuthRequest request);
    AuthResponse register(AuthRequest request, Role role);
}
