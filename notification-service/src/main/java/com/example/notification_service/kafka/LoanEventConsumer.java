package com.example.notification_service.kafka;

import com.example.notification_service.notification.NotificationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class LoanEventConsumer {

    private final NotificationService notificationService;

    public LoanEventConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(topics = "status-change-topic", groupId = "notification-service")
    public void consume(String message) {
        log.info("Consumed message: {}", message);
        //database me to we have already saved, here we will inform the user to check the status of the loan

    }
}
