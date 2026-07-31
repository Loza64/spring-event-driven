package com.server.app.domain.dto.product;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.server.app.domain.dto.category.CategoryResponseDto;

public record ProductResponseDto(
    Long id,
    String nombre,
    BigDecimal precio,
    Integer stock,
    CategoryResponseDto category,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    LocalDateTime deletedAt) {
}
