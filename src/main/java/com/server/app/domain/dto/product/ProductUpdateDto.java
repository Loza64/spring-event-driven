package com.server.app.domain.dto.product;

import java.math.BigDecimal;

import com.server.app.domain.dto.base.IdDto;

import jakarta.validation.constraints.*;

public record ProductUpdateDto(
    String nombre,
    @Positive BigDecimal precio,
    @Min(0) Integer stock,
    IdDto category) {
}
