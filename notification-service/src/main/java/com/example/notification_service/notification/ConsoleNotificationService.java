package com.example.notification_service.notification;

import com.example.notification_service.event.LoanStatusChangedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ConsoleNotificationService implements NotificationService{

    public void sendNotification(LoanStatusChangedEvent event, String message) {
        log.info("Notification sent for loanId: {}, userId: {}, newStatus: {}, message: {}", event.loanId(), event.userId(), event.newStatus(), message);
    }
}
