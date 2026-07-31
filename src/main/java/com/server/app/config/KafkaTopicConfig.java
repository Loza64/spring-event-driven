package com.server.app.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

  @Bean
  public NewTopic productoEventsTopic() {
    return TopicBuilder.name("producto-events")
        .partitions(3)
        .replicas(1)
        .build();
  }

  @Bean
  public NewTopic userSessionEventsTopic() {
    return TopicBuilder.name("user-session-events")
        .partitions(3)
        .replicas(1)
        .build();
  }
}