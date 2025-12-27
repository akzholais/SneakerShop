package com.example.demo.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record SneakerCreateRequest(
        @NotBlank String name,
        @NotNull BigDecimal price,
        @NotNull @Min(0) Integer stock,
        String description,
        @NotNull Long brandId
) {}
