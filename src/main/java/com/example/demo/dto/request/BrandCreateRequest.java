package com.example.demo.dto.request;

import jakarta.validation.constraints.NotBlank;

public record BrandCreateRequest(@NotBlank String name) {}
