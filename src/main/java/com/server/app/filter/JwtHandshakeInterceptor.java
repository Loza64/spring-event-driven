package com.server.app.filter;

import java.util.Map;

import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;

import com.server.app.config.JsonWebTokenProvider;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtHandshakeInterceptor implements HandshakeInterceptor {

  private final JsonWebTokenProvider jwtUtil;

  @Override
  public boolean beforeHandshake(ServerHttpRequest request, ServerHttpResponse response,
      WebSocketHandler wsHandler, Map<String, Object> attributes) {

    if (!(request instanceof ServletServerHttpRequest servletRequest)) {
      return false;
    }

    String token = servletRequest.getServletRequest().getParameter("token");

    if (token == null || token.isBlank()) {
      log.warn("Handshake WebSocket rechazado: falta token");
      return false;
    }

    if (jwtUtil.isTokenExpired(token)) {
      log.warn("Handshake WebSocket rechazado: token expirado");
      return false;
    }

    Long userId = jwtUtil.extractIdUser(token);

    if (userId == null) {
      log.warn("Handshake WebSocket rechazado: token inválido");
      return false;
    }

    attributes.put("userId", userId);
    attributes.put("token", token);
    return true;
  }

  @Override
  public void afterHandshake(ServerHttpRequest request, ServerHttpResponse response,
      WebSocketHandler wsHandler, @Nullable Exception exception) {
    if (exception != null) {
      log.error("Error después del handshake WebSocket", exception);
    }
  }
}