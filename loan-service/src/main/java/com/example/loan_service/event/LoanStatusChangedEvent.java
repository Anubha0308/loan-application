package com.example.loan_service.event;

import java.time.LocalDateTime;
import java.util.UUID;

public record LoanStatusChangedEvent(
        UUID eventId,
        String loanId,
        String userId,
        String newStatus,
        LocalDateTime occurredAt
) {}
