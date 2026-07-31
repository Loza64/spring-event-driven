package com.server.app.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

  public static final String PRODUCTO_EVENTS_QUEUE = "producto-events";
  public static final String USER_SESSION_EVENTS_QUEUE = "user-session-events";

  @Bean
  Queue productoEventsQueue() {
    return new Queue(PRODUCTO_EVENTS_QUEUE, true);
  }

  @Bean
  Queue userSessionEventsQueue() {
    return new Queue(USER_SESSION_EVENTS_QUEUE, true);
  }

  @Bean
  MessageConverter jsonMessageConverter() {
    return new Jackson2JsonMessageConverter();
  }
}