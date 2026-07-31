package com.server.app.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import com.server.app.config.RabbitMQConfig;
import com.server.app.domain.dto.product.ProductEventDto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class ProductEventListener {

  private final SimpMessagingTemplate messagingTemplate;

  @RabbitListener(queues = RabbitMQConfig.PRODUCTO_EVENTS_QUEUE)
  public void onProductEvent(ProductEventDto event) {
    log.info("Evento RabbitMQ recibido: {} -> producto {}", event.action(), event.product().id());
    messagingTemplate.convertAndSend("/topic/products", event);
    messagingTemplate.convertAndSend("/topic/products." + event.product().id(), event.product());
  }
}