package com.example.loan_service.kafka;

import lombok.extern.slf4j.Slf4j;
import com.example.loan_service.event.LoanStatusChangedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class LoanEventProducer {
    private final KafkaTemplate<String, Object> template;

    public LoanEventProducer(KafkaTemplate<String, Object> template) {
        this.template = template;
    }

    public void publish(LoanStatusChangedEvent event) {
        template.send("status-change-topic", String.valueOf(event.eventId()), event)//topic, key, value
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to publish eventId={}", event.eventId(), ex);
                    } else {
                        log.info("Published eventId={} to partition={} offset={}",
                                event.eventId(),
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    }
                });
    }
}
//we have made it asynchronous here by using whenComplete method
