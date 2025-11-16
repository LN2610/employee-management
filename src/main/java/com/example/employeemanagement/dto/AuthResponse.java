package com.example.employeemanagement.dto;

import com.example.employeemanagement.security.Role;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AuthResponse {
    private String token;
    private String username;
    private Role role;
}
