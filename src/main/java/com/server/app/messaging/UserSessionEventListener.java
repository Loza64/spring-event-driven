package com.server.app.messaging;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import com.server.app.domain.dto.session.UserSessionEventDto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserSessionEventListener {

  private final SimpMessagingTemplate messagingTemplate;

  @KafkaListener(topics = "user-session-events", groupId = "user-ws-gateway")
  public void onUserSessionEvent(UserSessionEventDto event) {
    log.info("Evento Kafka recibido: {} -> userId={}", event.type(), event.userId());

    messagingTemplate.convertAndSendToUser(
        event.userId().toString(),
        "/queue/session",
        event);
  }
}