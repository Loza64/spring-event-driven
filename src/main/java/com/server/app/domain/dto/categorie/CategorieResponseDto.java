package com.server.app.domain.dto.categorie;

import java.time.LocalDateTime;

public record CategorieResponseDto(
    Long id,
    String nombre,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    LocalDateTime deletedAt) {
}