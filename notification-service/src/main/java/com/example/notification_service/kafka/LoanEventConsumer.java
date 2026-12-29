package com.example.notification_service.kafka;

import com.example.notification_service.event.LoanStatusChangedEvent;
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
    public void consume(LoanStatusChangedEvent event) {
        log.info("Consumed message: {}", event.toString());
        //database me to we have already saved, here we will inform the user to check the status of the loan
        notificationService.sendNotification(event, "Your loan status has been updated. Please check your account for details.");
    }
}

//maybe now it should work
