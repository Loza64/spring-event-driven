package com.server.app.domain.dto.category;

import java.time.LocalDateTime;

public record CategoryResponseDto(
    Long id,
    String nombre,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    LocalDateTime deletedAt) {
}
