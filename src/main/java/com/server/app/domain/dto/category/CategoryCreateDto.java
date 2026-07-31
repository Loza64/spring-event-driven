package com.server.app.domain.dto.category;

import jakarta.validation.constraints.NotBlank;

public record CategoryCreateDto(
    @NotBlank(message = "El nombre es obligatorio") String nombre) {
}
