package com.example.demo.dto;

import com.example.demo.enums.Roles;

public record RegisterRequestDTO(
    String email,
    String name,
    Roles role,
    String phone,
    String password
) {
    
}
