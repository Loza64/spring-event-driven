package com.server.app.domain.dto.session;

public record UserSessionEventDto(Long userId, String type, String message) {
  // type: "BLOCKED", "ROLE_CHANGED", "PERMISSIONS_UPDATED"
}