package com.example.demo.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SneakerResponse(
        Long id,
        String name,
        BigDecimal price,
        Integer stock,
        String description,
        LocalDateTime createdAt,
        Long brandId,
        String brandName
) {}
