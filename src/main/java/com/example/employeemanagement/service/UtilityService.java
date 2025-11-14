package com.example.employeemanagement.service;

import org.springframework.stereotype.Service;

@Service
public class UtilityService {
    public String formatEmployeeName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "";
        }

        String[] words = name.trim().toLowerCase().split("\\s+");
        StringBuilder formatted = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                formatted.append(Character.toUpperCase(word.charAt(0)))
                         .append(word.substring(1))
                         .append(" ");
            }
        }

        return formatted.toString().trim();
    }

}

