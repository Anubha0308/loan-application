package com.example.loan_service.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic statusChangeTopic() {
        return TopicBuilder.name("status-change-topic")
                .partitions(3)
                .replicas(1)
                .build();
    }
}
//uses TopicBuilder

