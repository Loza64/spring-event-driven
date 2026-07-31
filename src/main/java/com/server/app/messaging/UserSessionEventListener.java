package com.server.app.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import com.server.app.config.RabbitMQConfig;
import com.server.app.domain.dto.session.UserSessionEventDto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserSessionEventListener {

  private final SimpMessagingTemplate messagingTemplate;

  @RabbitListener(queues = RabbitMQConfig.USER_SESSION_EVENTS_QUEUE)
  public void onUserSessionEvent(UserSessionEventDto event) {
    log.info("Evento RabbitMQ recibido: {} -> userId={}", event.type(), event.userId());
    messagingTemplate.convertAndSendToUser(event.userId().toString(), "/queue/session", event);
  }
}