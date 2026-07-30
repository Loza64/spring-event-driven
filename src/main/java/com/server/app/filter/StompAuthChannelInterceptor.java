package com.server.app.filter;

import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;

import com.server.app.config.JsonWebTokenProvider;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class StompAuthChannelInterceptor implements ChannelInterceptor {

  private final JsonWebTokenProvider jwtUtil;

  @Override
  public Message<?> preSend(Message<?> message, MessageChannel channel) {
    StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);

    if (accessor == null) {
      return message;
    }

    if (StompCommand.CONNECT.equals(accessor.getCommand())) {
      handleConnect(accessor);
    }

    if (StompCommand.SUBSCRIBE.equals(accessor.getCommand())) {
      handleSubscribe(accessor);
    }

    return message;
  }

  private void handleConnect(StompHeaderAccessor accessor) {
    String authHeader = accessor.getFirstNativeHeader("Authorization");

    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
      throw new AccessDeniedException("Falta token en la conexión STOMP");
    }

    String token = authHeader.substring(7);

    if (jwtUtil.isTokenExpired(token)) {
      throw new AccessDeniedException("Token expirado");
    }

    Long userId = jwtUtil.extractIdUser(token);

    if (userId == null) {
      throw new AccessDeniedException("Token inválido");
    }

    accessor.setUser(() -> userId.toString());
    log.info("Sesión STOMP conectada: userId={}, sessionId={}", userId, accessor.getSessionId());
  }

  private void handleSubscribe(StompHeaderAccessor accessor) {
    String destino = accessor.getDestination();
    if (destino == null)
      return;

    if (destino.startsWith("/topic/roles")) {
      log.info("Suscripción a destino restringido: {}", destino);
    }
  }
}