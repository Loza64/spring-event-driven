package com.server.app.domain.dto.product;

import java.math.BigDecimal;

import com.server.app.domain.dto.base.IdDto;

import jakarta.validation.constraints.*;

public record ProductCreateDto(
    @NotBlank String nombre,
    @NotNull @Positive BigDecimal precio,
    @NotNull @Min(0) Integer stock,
    @NotNull IdDto category) {
}
