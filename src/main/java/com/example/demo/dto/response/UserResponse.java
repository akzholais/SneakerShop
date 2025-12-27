package com.example.demo.dto.response;

import com.example.demo.entity.Role;
import com.example.demo.entity.UserStatus;

import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String email,
        String fullName,
        Role role,
        UserStatus status,
        LocalDateTime createdAt
) {}
