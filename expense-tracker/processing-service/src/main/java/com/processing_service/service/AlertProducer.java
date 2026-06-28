package com.processing_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.processing_service.constants.TransactionConstants;

@Slf4j
@Service
@RequiredArgsConstructor
public class AlertProducer {

    private static final String ALERT_TOPIC = "spend-alerts";
    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendAlert(String userId, Double totalSpend, Double limit) {
        String message = String.format(
        		TransactionConstants.alertFormat,
            userId, totalSpend, limit
        );

        kafkaTemplate.send(ALERT_TOPIC, userId, message);
        log.info("Alert sent for User: {} | Spend: {} | Limit: {}", userId, totalSpend, limit);
    }
}
