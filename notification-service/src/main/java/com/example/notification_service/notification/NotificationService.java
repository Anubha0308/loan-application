package com.example.notification_service.notification;

import com.example.notification_service.event.LoanStatusChangedEvent;

public interface NotificationService {
    void sendNotification(LoanStatusChangedEvent event, String message);
}
